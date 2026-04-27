import { TurboModuleRegistry, type TurboModule } from 'react-native';

export interface Spec extends TurboModule {
  onPayment(value: number): Promise<void>;

  onRefund(value: number, uuid: string): Promise<void>;
}

export default TurboModuleRegistry.getEnforcing<Spec>('SberCard');

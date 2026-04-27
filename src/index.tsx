import SberCard from './NativeSberCard';

export async function onPayment(value: number): Promise<void> {
  return await SberCard.onPayment(value);
}

export async function onRefund(value: number, uuid: string): Promise<void> {
  return await SberCard.onRefund(value, uuid);
}

package com.acme.finance.kit.money;

import java.util.List;
import java.util.Locale;

public final class Money {
    private Money() {}

    public static Amount of(int units, String currency) {
        return new Amount(units, currency.strip().toUpperCase(Locale.ROOT));
    }

    public static Amount total(List<Amount> amounts, String currency) {
        Amount sum = of(0, currency);
        for (Amount item : amounts) {
            Amount next = sum.plus(item);
            sum = next;
        }
        return sum;
    }
}

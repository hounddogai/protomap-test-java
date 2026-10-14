package com.acme.finance.kit.money;

import java.util.ArrayList;
import java.util.List;

/** An amount of money. Arithmetic refuses to mix currencies. */
public record Amount(int units, String currency) {
    public Amount plus(Amount other) {
        if (!currency.equals(other.currency())) {
            throw new IllegalStateException(String.format("cannot add %s to %s", other.currency(), currency));
        }
        return new Amount(units + other.units(), currency);
    }

    public Amount minus(Amount other) {
        if (!currency.equals(other.currency())) {
            throw new IllegalStateException(String.format("cannot subtract %s from %s", other.currency(), currency));
        }
        return new Amount(units - other.units(), currency);
    }

    public Amount scaled(double factor) {
        int units = (int) Math.floor((double) this.units * factor + 0.5);
        return new Amount(units, currency);
    }

    public boolean isZero() {
        return units == 0;
    }

    public String format() {
        int major = units / 100;
        int minor = Math.abs(units % 100);
        return String.format("%s %s.%s", currency, major, "0".repeat(Math.max(0, 2 - Integer.toString(minor).length())) + Integer.toString(minor));
    }

    public List<Amount> split(int count) {
        List<Amount> shares = new ArrayList<>();
        if (count <= 0) {
            return shares;
        }
        int base = this.units / count;
        int rest = this.units % count;
        for (int i = 0; i < count; i++) {
            int units = base;
            if (i < rest) {
                units++;
            }
            shares.add(new Amount(units, currency));
        }
        return shares;
    }
}

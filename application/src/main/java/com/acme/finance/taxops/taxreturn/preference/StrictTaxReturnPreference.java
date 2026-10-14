package com.acme.finance.taxops.taxreturn.preference;

import com.acme.finance.kit.text.Text;

/** A strict tax return preference. Its code is unique within a tenant. */
public final class StrictTaxReturnPreference {
    private final String code;
    private String name;
    private String category;
    private final String ownerId;
    private final double amount;
    private int quantity;
    private final double principal;
    private StrictTaxReturnPreferenceStatus status;

    public StrictTaxReturnPreference(
            String code,
            String name,
            String category,
            String ownerId,
            double amount,
            int quantity,
            double principal,
            StrictTaxReturnPreferenceStatus status) {
        this.code = code;
        this.name = name;
        this.category = category;
        this.ownerId = ownerId;
        this.amount = amount;
        this.quantity = quantity;
        this.principal = principal;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public double getAmount() {
        return amount;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getPrincipal() {
        return principal;
    }

    public StrictTaxReturnPreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(StrictTaxReturnPreferenceStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(StrictTaxReturnPreferenceStatus next) {
        switch (status) {
            case OPEN -> {
                return next == StrictTaxReturnPreferenceStatus.IN_REVIEW;
            }
            case IN_REVIEW -> {
                return next == StrictTaxReturnPreferenceStatus.RESOLVED || next == StrictTaxReturnPreferenceStatus.ARCHIVED;
            }
            case RESOLVED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(StrictTaxReturnPreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict tax return preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double projectedTotal() {
        return Math.round((double) quantity * amount * 100.0) / 100.0;
    }

    public StrictTaxReturnPreference copy() {
        return new StrictTaxReturnPreference(code, name, category, ownerId, amount, quantity, principal, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}

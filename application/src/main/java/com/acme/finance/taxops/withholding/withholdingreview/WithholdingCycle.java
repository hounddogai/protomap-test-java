package com.acme.finance.taxops.withholding.withholdingreview;

import com.acme.finance.kit.text.Text;

/** A withholding cycle. Its code is unique within a tenant. */
public final class WithholdingCycle {
    private final String code;
    private final String label;
    private final int quantity;
    private final String ownerId;
    private final String locale;
    private WithholdingCycleStatus status;

    public WithholdingCycle(
            String code,
            String label,
            int quantity,
            String ownerId,
            String locale,
            WithholdingCycleStatus status) {
        this.code = code;
        this.label = label;
        this.quantity = quantity;
        this.ownerId = ownerId;
        this.locale = locale;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getLocale() {
        return locale;
    }

    public WithholdingCycleStatus getStatus() {
        return status;
    }

    public void setStatus(WithholdingCycleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(WithholdingCycleStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == WithholdingCycleStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(WithholdingCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("withholding cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double measuredValue() {
        return (double) quantity;
    }

    public WithholdingCycle copy() {
        return new WithholdingCycle(code, label, quantity, ownerId, locale, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}

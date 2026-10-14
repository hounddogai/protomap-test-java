package com.acme.finance.spendctl.spendlimit.proposal;

import com.acme.finance.kit.text.Text;

/** A spend limit ledger. Its code is unique within a tenant. */
public final class SpendLimitLedger {
    private final String code;
    private final String label;
    private final String invoiceRef;
    private final int valueDate;
    private final boolean visible;
    private final String costCenter;
    private final int quantity;
    private final double cost;
    private final String source;
    private final int priority;
    private final double discount;
    private SpendLimitLedgerStatus status;

    public SpendLimitLedger(
            String code,
            String label,
            String invoiceRef,
            int valueDate,
            boolean visible,
            String costCenter,
            int quantity,
            double cost,
            String source,
            int priority,
            double discount,
            SpendLimitLedgerStatus status) {
        this.code = code;
        this.label = label;
        this.invoiceRef = invoiceRef;
        this.valueDate = valueDate;
        this.visible = visible;
        this.costCenter = costCenter;
        this.quantity = quantity;
        this.cost = cost;
        this.source = source;
        this.priority = priority;
        this.discount = discount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public int getValueDate() {
        return valueDate;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getCost() {
        return cost;
    }

    public String getSource() {
        return source;
    }

    public int getPriority() {
        return priority;
    }

    public double getDiscount() {
        return discount;
    }

    public SpendLimitLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(SpendLimitLedgerStatus status) {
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

    public boolean canMoveTo(SpendLimitLedgerStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == SpendLimitLedgerStatus.REJECTED || next == SpendLimitLedgerStatus.WITHDRAWN;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(SpendLimitLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("spend limit ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "spend limit ledger", code);
    }

    public double adjustedLoad() {
        return Math.round((cost + (double) quantity) * 100.0) / 100.0;
    }

    public SpendLimitLedger copy() {
        return new SpendLimitLedger(
                code,
                label,
                invoiceRef,
                valueDate,
                visible,
                costCenter,
                quantity,
                cost,
                source,
                priority,
                discount,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}

package com.acme.finance.closeops.consolidation.request;

import com.acme.finance.kit.text.Text;

/** A consolidation request. Its code is unique within a tenant. */
public final class ConsolidationRequest {
    private final String code;
    private final String label;
    private final String ledgerCode;
    private final int quantity;
    private final int valueDate;
    private final double cost;
    private final double amount;
    private final String entityCode;
    private ConsolidationRequestStatus status;

    public ConsolidationRequest(
            String code,
            String label,
            String ledgerCode,
            int quantity,
            int valueDate,
            double cost,
            double amount,
            String entityCode,
            ConsolidationRequestStatus status) {
        this.code = code;
        this.label = label;
        this.ledgerCode = ledgerCode;
        this.quantity = quantity;
        this.valueDate = valueDate;
        this.cost = cost;
        this.amount = amount;
        this.entityCode = entityCode;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getValueDate() {
        return valueDate;
    }

    public double getCost() {
        return cost;
    }

    public double getAmount() {
        return amount;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public ConsolidationRequestStatus getStatus() {
        return status;
    }

    public void setStatus(ConsolidationRequestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ConsolidationRequestStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case READY, DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == ConsolidationRequestStatus.DRAINING || next == ConsolidationRequestStatus.STOPPED;
            }
            case DRAINING -> {
                return next == ConsolidationRequestStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(ConsolidationRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("consolidation request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double adjustedLoad() {
        return Math.round(((double) valueDate + cost) * 100.0) / 100.0;
    }

    public ConsolidationRequest copy() {
        return new ConsolidationRequest(code, label, ledgerCode, quantity, valueDate, cost, amount, entityCode, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}

package com.acme.finance.investor.capitalcall.ledger;

import com.acme.finance.kit.text.Text;

/** One strict capital call mapping, with what the planners need to act on it. */
public final class StrictCapitalCallMapping {
    private final String code;
    private final String label;
    private final String glAccount;
    private final String currency;
    private final int valueDate;
    private final String description;
    private StrictCapitalCallMappingStatus status;

    public StrictCapitalCallMapping(
            String code,
            String label,
            String glAccount,
            String currency,
            int valueDate,
            String description,
            StrictCapitalCallMappingStatus status) {
        this.code = code;
        this.label = label;
        this.glAccount = glAccount;
        this.currency = currency;
        this.valueDate = valueDate;
        this.description = description;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getCurrency() {
        return currency;
    }

    public int getValueDate() {
        return valueDate;
    }

    public String getDescription() {
        return description;
    }

    public StrictCapitalCallMappingStatus getStatus() {
        return status;
    }

    public void setStatus(StrictCapitalCallMappingStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(StrictCapitalCallMappingStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == StrictCapitalCallMappingStatus.IN_PROGRESS || next == StrictCapitalCallMappingStatus.COMPLETED;
            }
            case IN_PROGRESS -> {
                return next == StrictCapitalCallMappingStatus.COMPLETED;
            }
            case COMPLETED -> {
                return next == StrictCapitalCallMappingStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(StrictCapitalCallMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict capital call mapping %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double measuredValue() {
        return (double) valueDate;
    }

    public StrictCapitalCallMapping copy() {
        return new StrictCapitalCallMapping(code, label, glAccount, currency, valueDate, description, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}

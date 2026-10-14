package com.acme.finance.cashmgmt.bankstatement.agreement;

import com.acme.finance.kit.text.Text;

/** A fallback bank statement request as the bank statement team keeps it. */
public final class FallbackBankStatementRequest {
    private String code;
    private String name;
    private String label;
    private String currency;
    private int durationMinutes;
    private final String ownerId;
    private FallbackBankStatementRequestStatus status;

    public FallbackBankStatementRequest(
            String code,
            String name,
            String label,
            String currency,
            int durationMinutes,
            String ownerId,
            FallbackBankStatementRequestStatus status) {
        this.code = code;
        this.name = name;
        this.label = label;
        this.currency = currency;
        this.durationMinutes = durationMinutes;
        this.ownerId = ownerId;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public FallbackBankStatementRequestStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackBankStatementRequestStatus status) {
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

    public boolean canMoveTo(FallbackBankStatementRequestStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case WITHDRAWN -> {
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

    public void moveTo(FallbackBankStatementRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback bank statement request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "fallback bank statement request", code);
    }

    public double measuredValue() {
        return (double) durationMinutes;
    }

    public FallbackBankStatementRequest copy() {
        return new FallbackBankStatementRequest(code, name, label, currency, durationMinutes, ownerId, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}

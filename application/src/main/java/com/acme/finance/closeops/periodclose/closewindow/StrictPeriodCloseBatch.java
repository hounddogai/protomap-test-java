package com.acme.finance.closeops.periodclose.closewindow;

import com.acme.finance.kit.text.Text;

/** A strict period close batch. Its code is unique within a tenant. */
public final class StrictPeriodCloseBatch {
    private String code;
    private String name;
    private String glAccount;
    private final boolean approved;
    private String source;
    private final String country;
    private final int valueDate;
    private StrictPeriodCloseBatchStatus status;

    public StrictPeriodCloseBatch(
            String code,
            String name,
            String glAccount,
            boolean approved,
            String source,
            String country,
            int valueDate,
            StrictPeriodCloseBatchStatus status) {
        this.code = code;
        this.name = name;
        this.glAccount = glAccount;
        this.approved = approved;
        this.source = source;
        this.country = country;
        this.valueDate = valueDate;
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

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getCountry() {
        return country;
    }

    public int getValueDate() {
        return valueDate;
    }

    public StrictPeriodCloseBatchStatus getStatus() {
        return status;
    }

    public void setStatus(StrictPeriodCloseBatchStatus status) {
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

    public boolean canMoveTo(StrictPeriodCloseBatchStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED, IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == StrictPeriodCloseBatchStatus.IN_PROGRESS || next == StrictPeriodCloseBatchStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(StrictPeriodCloseBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict period close batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double measuredValue() {
        return (double) valueDate;
    }

    public StrictPeriodCloseBatch copy() {
        return new StrictPeriodCloseBatch(code, name, glAccount, approved, source, country, valueDate, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}

package com.acme.finance.fpna.allocation.policy;

import com.acme.finance.kit.text.Text;

/** A strict allocation notice. Its code is unique within a tenant. */
public final class StrictAllocationNotice {
    private final String code;
    private String label;
    private int durationMinutes;
    private final double amount;
    private String fiscalPeriod;
    private final String currency;
    private StrictAllocationNoticeStatus status;

    public StrictAllocationNotice(
            String code,
            String label,
            int durationMinutes,
            double amount,
            String fiscalPeriod,
            String currency,
            StrictAllocationNoticeStatus status) {
        this.code = code;
        this.label = label;
        this.durationMinutes = durationMinutes;
        this.amount = amount;
        this.fiscalPeriod = fiscalPeriod;
        this.currency = currency;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public double getAmount() {
        return amount;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
    }

    public String getCurrency() {
        return currency;
    }

    public StrictAllocationNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(StrictAllocationNoticeStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(StrictAllocationNoticeStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == StrictAllocationNoticeStatus.PENDING || next == StrictAllocationNoticeStatus.ACTIVE;
            }
            case PENDING -> {
                return next == StrictAllocationNoticeStatus.ACTIVE;
            }
            case ACTIVE -> {
                return next == StrictAllocationNoticeStatus.SUSPENDED || next == StrictAllocationNoticeStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == StrictAllocationNoticeStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(StrictAllocationNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict allocation notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "strict allocation notice", code);
    }

    public double netLoad() {
        return Math.round(((double) durationMinutes + amount) * 100.0) / 100.0;
    }

    public StrictAllocationNotice copy() {
        return new StrictAllocationNotice(code, label, durationMinutes, amount, fiscalPeriod, currency, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}

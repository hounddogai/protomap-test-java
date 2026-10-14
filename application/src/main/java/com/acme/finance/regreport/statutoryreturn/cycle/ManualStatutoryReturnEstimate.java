package com.acme.finance.regreport.statutoryreturn.cycle;

import com.acme.finance.kit.text.Text;

/** A manual statutory return estimate as the statutory return team keeps it. */
public final class ManualStatutoryReturnEstimate {
    private final String code;
    private String name;
    private final double margin;
    private String externalRef;
    private int durationMinutes;
    private final String currency;
    private final String category;
    private final double rate;
    private final double amount;
    private final int sequence;
    private ManualStatutoryReturnEstimateStatus status;

    public ManualStatutoryReturnEstimate(
            String code,
            String name,
            double margin,
            String externalRef,
            int durationMinutes,
            String currency,
            String category,
            double rate,
            double amount,
            int sequence,
            ManualStatutoryReturnEstimateStatus status) {
        this.code = code;
        this.name = name;
        this.margin = margin;
        this.externalRef = externalRef;
        this.durationMinutes = durationMinutes;
        this.currency = currency;
        this.category = category;
        this.rate = rate;
        this.amount = amount;
        this.sequence = sequence;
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

    public double getMargin() {
        return margin;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public String getCurrency() {
        return currency;
    }

    public String getCategory() {
        return category;
    }

    public double getRate() {
        return rate;
    }

    public double getAmount() {
        return amount;
    }

    public int getSequence() {
        return sequence;
    }

    public ManualStatutoryReturnEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(ManualStatutoryReturnEstimateStatus status) {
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

    public boolean canMoveTo(ManualStatutoryReturnEstimateStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == ManualStatutoryReturnEstimateStatus.READY || next == ManualStatutoryReturnEstimateStatus.STOPPED;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == ManualStatutoryReturnEstimateStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(ManualStatutoryReturnEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual statutory return estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "manual statutory return estimate", code);
    }

    public double projectedLoad() {
        return Math.round((margin - (double) durationMinutes) * 100.0) / 100.0;
    }

    public ManualStatutoryReturnEstimate copy() {
        return new ManualStatutoryReturnEstimate(
                code,
                name,
                margin,
                externalRef,
                durationMinutes,
                currency,
                category,
                rate,
                amount,
                sequence,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}

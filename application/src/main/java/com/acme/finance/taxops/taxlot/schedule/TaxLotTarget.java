package com.acme.finance.taxops.taxlot.schedule;

import com.acme.finance.kit.text.Text;

/** One tax lot target, with what the planners need to act on it. */
public final class TaxLotTarget {
    private String code;
    private final String name;
    private final double approvalLimit;
    private final String unit;
    private int tenorDays;
    private String channel;
    private final double ceiling;
    private final int bookingDate;
    private int startsAt;
    private final double maximum;
    private final int batchSize;
    private TaxLotTargetStatus status;

    public TaxLotTarget(
            String code,
            String name,
            double approvalLimit,
            String unit,
            int tenorDays,
            String channel,
            double ceiling,
            int bookingDate,
            int startsAt,
            double maximum,
            int batchSize,
            TaxLotTargetStatus status) {
        this.code = code;
        this.name = name;
        this.approvalLimit = approvalLimit;
        this.unit = unit;
        this.tenorDays = tenorDays;
        this.channel = channel;
        this.ceiling = ceiling;
        this.bookingDate = bookingDate;
        this.startsAt = startsAt;
        this.maximum = maximum;
        this.batchSize = batchSize;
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

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getUnit() {
        return unit;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public double getCeiling() {
        return ceiling;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public double getMaximum() {
        return maximum;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public TaxLotTargetStatus getStatus() {
        return status;
    }

    public void setStatus(TaxLotTargetStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(TaxLotTargetStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == TaxLotTargetStatus.DONE;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TaxLotTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax lot target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "tax lot target", code);
    }

    public double adjustedLoad() {
        return Math.round((ceiling - (double) startsAt) * 100.0) / 100.0;
    }

    public TaxLotTarget copy() {
        return new TaxLotTarget(
                code,
                name,
                approvalLimit,
                unit,
                tenorDays,
                channel,
                ceiling,
                bookingDate,
                startsAt,
                maximum,
                batchSize,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}

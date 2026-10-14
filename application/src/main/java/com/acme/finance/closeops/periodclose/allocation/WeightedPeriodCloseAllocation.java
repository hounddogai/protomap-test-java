package com.acme.finance.closeops.periodclose.allocation;

import com.acme.finance.kit.text.Text;

/** A weighted period close allocation as the period close team keeps it. */
public final class WeightedPeriodCloseAllocation {
    private String code;
    private String label;
    private final String channel;
    private final int bookingDate;
    private String ledgerCode;
    private double margin;
    private final double ratio;
    private WeightedPeriodCloseAllocationStatus status;

    public WeightedPeriodCloseAllocation(
            String code,
            String label,
            String channel,
            int bookingDate,
            String ledgerCode,
            double margin,
            double ratio,
            WeightedPeriodCloseAllocationStatus status) {
        this.code = code;
        this.label = label;
        this.channel = channel;
        this.bookingDate = bookingDate;
        this.ledgerCode = ledgerCode;
        this.margin = margin;
        this.ratio = ratio;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getChannel() {
        return channel;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public double getMargin() {
        return margin;
    }

    public void setMargin(double margin) {
        this.margin = margin;
    }

    public double getRatio() {
        return ratio;
    }

    public WeightedPeriodCloseAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedPeriodCloseAllocationStatus status) {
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

    public boolean canMoveTo(WeightedPeriodCloseAllocationStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == WeightedPeriodCloseAllocationStatus.DONE || next == WeightedPeriodCloseAllocationStatus.FAILED;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == WeightedPeriodCloseAllocationStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(WeightedPeriodCloseAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted period close allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double weightedExposure() {
        return Math.round(margin * ratio * 100.0) / 100.0;
    }

    public WeightedPeriodCloseAllocation copy() {
        return new WeightedPeriodCloseAllocation(code, label, channel, bookingDate, ledgerCode, margin, ratio, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}

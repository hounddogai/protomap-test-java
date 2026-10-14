package com.acme.finance.investor.fund.recorditem;

import com.acme.finance.kit.text.Text;

/** The record of a fund threshold and its current status. */
public final class FundThreshold {
    private String code;
    private final String title;
    private final int valueDate;
    private final int tenorDays;
    private int limit;
    private String checksum;
    private final double fxRate;
    private final double threshold;
    private String label;
    private FundThresholdStatus status;

    public FundThreshold(
            String code,
            String title,
            int valueDate,
            int tenorDays,
            int limit,
            String checksum,
            double fxRate,
            double threshold,
            String label,
            FundThresholdStatus status) {
        this.code = code;
        this.title = title;
        this.valueDate = valueDate;
        this.tenorDays = tenorDays;
        this.limit = limit;
        this.checksum = checksum;
        this.fxRate = fxRate;
        this.threshold = threshold;
        this.label = label;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public int getValueDate() {
        return valueDate;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public double getFxRate() {
        return fxRate;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public FundThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(FundThresholdStatus status) {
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

    public boolean canMoveTo(FundThresholdStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == FundThresholdStatus.STOPPED;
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
                return next == FundThresholdStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(FundThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fund threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "fund threshold", code);
    }

    public double projectedVolume() {
        return Math.round(((double) valueDate - threshold) * 100.0) / 100.0;
    }

    public FundThreshold copy() {
        return new FundThreshold(code, title, valueDate, tenorDays, limit, checksum, fxRate, threshold, label, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}

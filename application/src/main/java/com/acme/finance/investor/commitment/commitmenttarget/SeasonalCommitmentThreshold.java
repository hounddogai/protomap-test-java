package com.acme.finance.investor.commitment.commitmenttarget;

import com.acme.finance.kit.text.Text;

/** One seasonal commitment threshold, with what the planners need to act on it. */
public final class SeasonalCommitmentThreshold {
    private final String code;
    private final String title;
    private final String reviewer;
    private final int windowDays;
    private final int tenorDays;
    private final double cost;
    private final String phone;
    private final String source;
    private SeasonalCommitmentThresholdStatus status;

    public SeasonalCommitmentThreshold(
            String code,
            String title,
            String reviewer,
            int windowDays,
            int tenorDays,
            double cost,
            String phone,
            String source,
            SeasonalCommitmentThresholdStatus status) {
        this.code = code;
        this.title = title;
        this.reviewer = reviewer;
        this.windowDays = windowDays;
        this.tenorDays = tenorDays;
        this.cost = cost;
        this.phone = phone;
        this.source = source;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getReviewer() {
        return reviewer;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public double getCost() {
        return cost;
    }

    public String getPhone() {
        return phone;
    }

    public String getSource() {
        return source;
    }

    public SeasonalCommitmentThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalCommitmentThresholdStatus status) {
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

    public boolean canMoveTo(SeasonalCommitmentThresholdStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING, READY -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == SeasonalCommitmentThresholdStatus.READY || next == SeasonalCommitmentThresholdStatus.STOPPED;
            }
            case READY -> {
                return next == SeasonalCommitmentThresholdStatus.DRAINING || next == SeasonalCommitmentThresholdStatus.STOPPED;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(SeasonalCommitmentThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal commitment threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double netValue() {
        return Math.round((cost + (double) windowDays) * 100.0) / 100.0;
    }

    public SeasonalCommitmentThreshold copy() {
        return new SeasonalCommitmentThreshold(
                code,
                title,
                reviewer,
                windowDays,
                tenorDays,
                cost,
                phone,
                source,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}

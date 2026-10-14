package com.acme.finance.leasing.rightofuse.proposal;

import com.acme.finance.kit.text.Text;

/** One adaptive right of use quota, with what the planners need to act on it. */
public final class AdaptiveRightOfUseQuota {
    private final String code;
    private final String title;
    private final String region;
    private int sequence;
    private double margin;
    private final double rate;
    private AdaptiveRightOfUseQuotaStatus status;

    public AdaptiveRightOfUseQuota(
            String code,
            String title,
            String region,
            int sequence,
            double margin,
            double rate,
            AdaptiveRightOfUseQuotaStatus status) {
        this.code = code;
        this.title = title;
        this.region = region;
        this.sequence = sequence;
        this.margin = margin;
        this.rate = rate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getRegion() {
        return region;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public double getMargin() {
        return margin;
    }

    public void setMargin(double margin) {
        this.margin = margin;
    }

    public double getRate() {
        return rate;
    }

    public AdaptiveRightOfUseQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveRightOfUseQuotaStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AdaptiveRightOfUseQuotaStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == AdaptiveRightOfUseQuotaStatus.REOPENED || next == AdaptiveRightOfUseQuotaStatus.ARCHIVED;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == AdaptiveRightOfUseQuotaStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveRightOfUseQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive right of use quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double weightedExposure() {
        return Math.round(((double) sequence - rate) * 100.0) / 100.0;
    }

    public AdaptiveRightOfUseQuota copy() {
        return new AdaptiveRightOfUseQuota(code, title, region, sequence, margin, rate, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}

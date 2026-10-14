package com.acme.finance.credit.rating.budget;

import com.acme.finance.kit.text.Text;

/** One rating milestone, with what the planners need to act on it. */
public final class RatingMilestone {
    private String code;
    private final String title;
    private int graceDays;
    private final String externalRef;
    private int version;
    private final int sequence;
    private final double rate;
    private final double threshold;
    private RatingMilestoneStatus status;

    public RatingMilestone(
            String code,
            String title,
            int graceDays,
            String externalRef,
            int version,
            int sequence,
            double rate,
            double threshold,
            RatingMilestoneStatus status) {
        this.code = code;
        this.title = title;
        this.graceDays = graceDays;
        this.externalRef = externalRef;
        this.version = version;
        this.sequence = sequence;
        this.rate = rate;
        this.threshold = threshold;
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

    public int getGraceDays() {
        return graceDays;
    }

    public void setGraceDays(int graceDays) {
        this.graceDays = graceDays;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int getSequence() {
        return sequence;
    }

    public double getRate() {
        return rate;
    }

    public double getThreshold() {
        return threshold;
    }

    public RatingMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(RatingMilestoneStatus status) {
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

    public boolean canMoveTo(RatingMilestoneStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED -> {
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
                return next == RatingMilestoneStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(RatingMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rating milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double netVolume() {
        return Math.round(((double) version + rate) * 100.0) / 100.0;
    }

    public RatingMilestone copy() {
        return new RatingMilestone(code, title, graceDays, externalRef, version, sequence, rate, threshold, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}

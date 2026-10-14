package com.acme.finance.revrec.deferral.deferralestimate;

import com.acme.finance.kit.text.Text;

/** One adaptive deferral estimate, with what the planners need to act on it. */
public final class AdaptiveDeferralEstimate {
    private final String code;
    private final String title;
    private int endsAt;
    private final String reviewer;
    private String counterparty;
    private AdaptiveDeferralEstimateStatus status;

    public AdaptiveDeferralEstimate(
            String code,
            String title,
            int endsAt,
            String reviewer,
            String counterparty,
            AdaptiveDeferralEstimateStatus status) {
        this.code = code;
        this.title = title;
        this.endsAt = endsAt;
        this.reviewer = reviewer;
        this.counterparty = counterparty;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getReviewer() {
        return reviewer;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public AdaptiveDeferralEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveDeferralEstimateStatus status) {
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

    public boolean canMoveTo(AdaptiveDeferralEstimateStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == AdaptiveDeferralEstimateStatus.READY || next == AdaptiveDeferralEstimateStatus.STOPPED;
            }
            case READY -> {
                return next == AdaptiveDeferralEstimateStatus.STOPPED;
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

    public void moveTo(AdaptiveDeferralEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive deferral estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double measuredValue() {
        return (double) endsAt;
    }

    public AdaptiveDeferralEstimate copy() {
        return new AdaptiveDeferralEstimate(code, title, endsAt, reviewer, counterparty, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}

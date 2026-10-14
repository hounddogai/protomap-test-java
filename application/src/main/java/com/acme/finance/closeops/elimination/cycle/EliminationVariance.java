package com.acme.finance.closeops.elimination.cycle;

import com.acme.finance.kit.text.Text;

/** The record of a elimination variance and its current status. */
public final class EliminationVariance {
    private final String code;
    private final String name;
    private final String region;
    private final double minimum;
    private int endsAt;
    private final boolean pinned;
    private final boolean approved;
    private final int retries;
    private final double rate;
    private final double threshold;
    private EliminationVarianceStatus status;

    public EliminationVariance(
            String code,
            String name,
            String region,
            double minimum,
            int endsAt,
            boolean pinned,
            boolean approved,
            int retries,
            double rate,
            double threshold,
            EliminationVarianceStatus status) {
        this.code = code;
        this.name = name;
        this.region = region;
        this.minimum = minimum;
        this.endsAt = endsAt;
        this.pinned = pinned;
        this.approved = approved;
        this.retries = retries;
        this.rate = rate;
        this.threshold = threshold;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getRegion() {
        return region;
    }

    public double getMinimum() {
        return minimum;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public boolean isPinned() {
        return pinned;
    }

    public boolean isApproved() {
        return approved;
    }

    public int getRetries() {
        return retries;
    }

    public double getRate() {
        return rate;
    }

    public double getThreshold() {
        return threshold;
    }

    public EliminationVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(EliminationVarianceStatus status) {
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

    public boolean canMoveTo(EliminationVarianceStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == EliminationVarianceStatus.RUNNING;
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

    public void moveTo(EliminationVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("elimination variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "elimination variance", code);
    }

    public double netTotal() {
        return Math.round((double) retries * (double) endsAt * 100.0) / 100.0;
    }

    public EliminationVariance copy() {
        return new EliminationVariance(
                code,
                name,
                region,
                minimum,
                endsAt,
                pinned,
                approved,
                retries,
                rate,
                threshold,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}

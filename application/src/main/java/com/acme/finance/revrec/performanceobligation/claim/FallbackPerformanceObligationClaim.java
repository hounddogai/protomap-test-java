package com.acme.finance.revrec.performanceobligation.claim;

import com.acme.finance.kit.text.Text;

/** One fallback performance obligation claim, with what the planners need to act on it. */
public final class FallbackPerformanceObligationClaim {
    private final String code;
    private final String name;
    private final String country;
    private final String title;
    private int revision;
    private final String region;
    private final int retries;
    private final String channel;
    private final int valueDate;
    private final double cost;
    private FallbackPerformanceObligationClaimStatus status;

    public FallbackPerformanceObligationClaim(
            String code,
            String name,
            String country,
            String title,
            int revision,
            String region,
            int retries,
            String channel,
            int valueDate,
            double cost,
            FallbackPerformanceObligationClaimStatus status) {
        this.code = code;
        this.name = name;
        this.country = country;
        this.title = title;
        this.revision = revision;
        this.region = region;
        this.retries = retries;
        this.channel = channel;
        this.valueDate = valueDate;
        this.cost = cost;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getCountry() {
        return country;
    }

    public String getTitle() {
        return title;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getRegion() {
        return region;
    }

    public int getRetries() {
        return retries;
    }

    public String getChannel() {
        return channel;
    }

    public int getValueDate() {
        return valueDate;
    }

    public double getCost() {
        return cost;
    }

    public FallbackPerformanceObligationClaimStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackPerformanceObligationClaimStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(FallbackPerformanceObligationClaimStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == FallbackPerformanceObligationClaimStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(FallbackPerformanceObligationClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback performance obligation claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double projectedLoad() {
        return Math.round(cost * (double) retries * 100.0) / 100.0;
    }

    public FallbackPerformanceObligationClaim copy() {
        return new FallbackPerformanceObligationClaim(
                code,
                name,
                country,
                title,
                revision,
                region,
                retries,
                channel,
                valueDate,
                cost,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}

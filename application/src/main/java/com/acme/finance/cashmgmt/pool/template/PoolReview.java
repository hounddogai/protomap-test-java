package com.acme.finance.cashmgmt.pool.template;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One pool review, with what the planners need to act on it. */
public final class PoolReview {
    private final String code;
    private String name;
    private final boolean approved;
    private String region;
    private final String fiscalPeriod;
    private final double score;
    private final int retries;
    private final Map<String, String> attributes;
    private final String externalRef;
    private PoolReviewStatus status;

    public PoolReview(
            String code,
            String name,
            boolean approved,
            String region,
            String fiscalPeriod,
            double score,
            int retries,
            Map<String, String> attributes,
            String externalRef,
            PoolReviewStatus status) {
        this.code = code;
        this.name = name;
        this.approved = approved;
        this.region = region;
        this.fiscalPeriod = fiscalPeriod;
        this.score = score;
        this.retries = retries;
        this.attributes = attributes;
        this.externalRef = externalRef;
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

    public boolean isApproved() {
        return approved;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public double getScore() {
        return score;
    }

    public int getRetries() {
        return retries;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public PoolReviewStatus getStatus() {
        return status;
    }

    public void setStatus(PoolReviewStatus status) {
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

    public boolean canMoveTo(PoolReviewStatus next) {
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
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == PoolReviewStatus.STOPPED;
            }
            case DRAINING -> {
                return next == PoolReviewStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(PoolReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pool review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "pool review", code);
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double effectiveValue() {
        return Math.round(((double) retries + score) * 100.0) / 100.0;
    }

    public PoolReview copy() {
        return new PoolReview(
                code,
                name,
                approved,
                region,
                fiscalPeriod,
                score,
                retries,
                attributes,
                externalRef,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}

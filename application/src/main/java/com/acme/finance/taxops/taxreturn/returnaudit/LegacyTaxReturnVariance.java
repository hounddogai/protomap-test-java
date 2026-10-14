package com.acme.finance.taxops.taxreturn.returnaudit;

import com.acme.finance.kit.text.Text;

/** A legacy tax return variance. Its code is unique within a tenant. */
public final class LegacyTaxReturnVariance {
    private final String code;
    private String name;
    private String source;
    private final int retries;
    private final double maximum;
    private String region;
    private final double ceiling;
    private int expiresAt;
    private final String reviewer;
    private LegacyTaxReturnVarianceStatus status;

    public LegacyTaxReturnVariance(
            String code,
            String name,
            String source,
            int retries,
            double maximum,
            String region,
            double ceiling,
            int expiresAt,
            String reviewer,
            LegacyTaxReturnVarianceStatus status) {
        this.code = code;
        this.name = name;
        this.source = source;
        this.retries = retries;
        this.maximum = maximum;
        this.region = region;
        this.ceiling = ceiling;
        this.expiresAt = expiresAt;
        this.reviewer = reviewer;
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

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public int getRetries() {
        return retries;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public double getCeiling() {
        return ceiling;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getReviewer() {
        return reviewer;
    }

    public LegacyTaxReturnVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyTaxReturnVarianceStatus status) {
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

    public boolean canMoveTo(LegacyTaxReturnVarianceStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == LegacyTaxReturnVarianceStatus.WITHDRAWN;
            }
            case APPROVED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(LegacyTaxReturnVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy tax return variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "legacy tax return variance", code);
    }

    public double weightedValue() {
        return Math.round(((double) expiresAt + (double) retries) * 100.0) / 100.0;
    }

    public LegacyTaxReturnVariance copy() {
        return new LegacyTaxReturnVariance(
                code,
                name,
                source,
                retries,
                maximum,
                region,
                ceiling,
                expiresAt,
                reviewer,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}

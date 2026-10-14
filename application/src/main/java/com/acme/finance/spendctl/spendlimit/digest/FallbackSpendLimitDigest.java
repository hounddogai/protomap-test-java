package com.acme.finance.spendctl.spendlimit.digest;

import com.acme.finance.kit.text.Text;

/** One fallback spend limit digest, with what the planners need to act on it. */
public final class FallbackSpendLimitDigest {
    private final String code;
    private final String name;
    private final double budget;
    private final double maximum;
    private String unit;
    private String country;
    private int version;
    private final String externalRef;
    private double principal;
    private FallbackSpendLimitDigestStatus status;

    public FallbackSpendLimitDigest(
            String code,
            String name,
            double budget,
            double maximum,
            String unit,
            String country,
            int version,
            String externalRef,
            double principal,
            FallbackSpendLimitDigestStatus status) {
        this.code = code;
        this.name = name;
        this.budget = budget;
        this.maximum = maximum;
        this.unit = unit;
        this.country = country;
        this.version = version;
        this.externalRef = externalRef;
        this.principal = principal;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getBudget() {
        return budget;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public double getPrincipal() {
        return principal;
    }

    public void setPrincipal(double principal) {
        this.principal = principal;
    }

    public FallbackSpendLimitDigestStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackSpendLimitDigestStatus status) {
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

    public boolean canMoveTo(FallbackSpendLimitDigestStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == FallbackSpendLimitDigestStatus.GRANTED;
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
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(FallbackSpendLimitDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback spend limit digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double adjustedVolume() {
        return Math.round(maximum * principal * 100.0) / 100.0;
    }

    public FallbackSpendLimitDigest copy() {
        return new FallbackSpendLimitDigest(
                code,
                name,
                budget,
                maximum,
                unit,
                country,
                version,
                externalRef,
                principal,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}

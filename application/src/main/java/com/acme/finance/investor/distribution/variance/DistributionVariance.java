package com.acme.finance.investor.distribution.variance;

import com.acme.finance.kit.text.Text;

/** One distribution variance, with what the planners need to act on it. */
public final class DistributionVariance {
    private final String code;
    private final String name;
    private final int limit;
    private final String description;
    private int updatedAt;
    private final double ceiling;
    private final int durationMinutes;
    private String glAccount;
    private final String checksum;
    private DistributionVarianceStatus status;

    public DistributionVariance(
            String code,
            String name,
            int limit,
            String description,
            int updatedAt,
            double ceiling,
            int durationMinutes,
            String glAccount,
            String checksum,
            DistributionVarianceStatus status) {
        this.code = code;
        this.name = name;
        this.limit = limit;
        this.description = description;
        this.updatedAt = updatedAt;
        this.ceiling = ceiling;
        this.durationMinutes = durationMinutes;
        this.glAccount = glAccount;
        this.checksum = checksum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getLimit() {
        return limit;
    }

    public String getDescription() {
        return description;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public double getCeiling() {
        return ceiling;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public String getChecksum() {
        return checksum;
    }

    public DistributionVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(DistributionVarianceStatus status) {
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

    public boolean canMoveTo(DistributionVarianceStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(DistributionVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("distribution variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double netLoad() {
        return Math.round(ceiling * (double) durationMinutes * 100.0) / 100.0;
    }

    public DistributionVariance copy() {
        return new DistributionVariance(
                code,
                name,
                limit,
                description,
                updatedAt,
                ceiling,
                durationMinutes,
                glAccount,
                checksum,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}

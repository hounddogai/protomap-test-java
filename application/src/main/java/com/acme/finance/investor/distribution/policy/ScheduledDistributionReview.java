package com.acme.finance.investor.distribution.policy;

import com.acme.finance.kit.text.Text;

/** A scheduled distribution review. Its code is unique within a tenant. */
public final class ScheduledDistributionReview {
    private final String code;
    private String name;
    private String glAccount;
    private final int retries;
    private double exposure;
    private final int attempts;
    private final double principal;
    private final int graceDays;
    private String phone;
    private ScheduledDistributionReviewStatus status;

    public ScheduledDistributionReview(
            String code,
            String name,
            String glAccount,
            int retries,
            double exposure,
            int attempts,
            double principal,
            int graceDays,
            String phone,
            ScheduledDistributionReviewStatus status) {
        this.code = code;
        this.name = name;
        this.glAccount = glAccount;
        this.retries = retries;
        this.exposure = exposure;
        this.attempts = attempts;
        this.principal = principal;
        this.graceDays = graceDays;
        this.phone = phone;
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

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public int getRetries() {
        return retries;
    }

    public double getExposure() {
        return exposure;
    }

    public void setExposure(double exposure) {
        this.exposure = exposure;
    }

    public int getAttempts() {
        return attempts;
    }

    public double getPrincipal() {
        return principal;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public ScheduledDistributionReviewStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledDistributionReviewStatus status) {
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

    public boolean canMoveTo(ScheduledDistributionReviewStatus next) {
        switch (status) {
            case OPEN -> {
                return next == ScheduledDistributionReviewStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(ScheduledDistributionReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled distribution review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "scheduled distribution review", code);
    }

    public double effectiveVolume() {
        return Math.round((double) retries * principal * 100.0) / 100.0;
    }

    public ScheduledDistributionReview copy() {
        return new ScheduledDistributionReview(
                code,
                name,
                glAccount,
                retries,
                exposure,
                attempts,
                principal,
                graceDays,
                phone,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}

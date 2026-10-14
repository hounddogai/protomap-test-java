package com.acme.finance.cashmgmt.pool.poolbudget;

import com.acme.finance.kit.text.Text;

/** The record of a fallback pool policy and its current status. */
public final class FallbackPoolPolicy {
    private String code;
    private String title;
    private int revision;
    private double interestRate;
    private int version;
    private FallbackPoolPolicyStatus status;

    public FallbackPoolPolicy(
            String code,
            String title,
            int revision,
            double interestRate,
            int version,
            FallbackPoolPolicyStatus status) {
        this.code = code;
        this.title = title;
        this.revision = revision;
        this.interestRate = interestRate;
        this.version = version;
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

    public void setTitle(String title) {
        this.title = title;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public FallbackPoolPolicyStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackPoolPolicyStatus status) {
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

    public boolean canMoveTo(FallbackPoolPolicyStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == FallbackPoolPolicyStatus.REJECTED;
            }
            case APPROVED -> {
                return next == FallbackPoolPolicyStatus.REJECTED;
            }
            case REJECTED -> {
                return next == FallbackPoolPolicyStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(FallbackPoolPolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback pool policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double netVolume() {
        return Math.round(interestRate * (double) revision * 100.0) / 100.0;
    }

    public FallbackPoolPolicy copy() {
        return new FallbackPoolPolicy(code, title, revision, interestRate, version, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}

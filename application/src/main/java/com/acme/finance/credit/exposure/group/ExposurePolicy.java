package com.acme.finance.credit.exposure.group;

import com.acme.finance.kit.text.Text;

/** A exposure policy as the exposure team keeps it. */
public final class ExposurePolicy {
    private final String code;
    private final String name;
    private final int tenorDays;
    private int expiresAt;
    private final String checksum;
    private ExposurePolicyStatus status;

    public ExposurePolicy(
            String code,
            String name,
            int tenorDays,
            int expiresAt,
            String checksum,
            ExposurePolicyStatus status) {
        this.code = code;
        this.name = name;
        this.tenorDays = tenorDays;
        this.expiresAt = expiresAt;
        this.checksum = checksum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getChecksum() {
        return checksum;
    }

    public ExposurePolicyStatus getStatus() {
        return status;
    }

    public void setStatus(ExposurePolicyStatus status) {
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

    public boolean canMoveTo(ExposurePolicyStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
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
                return next == ExposurePolicyStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(ExposurePolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("exposure policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double adjustedTotal() {
        return Math.round(((double) tenorDays - (double) expiresAt) * 100.0) / 100.0;
    }

    public ExposurePolicy copy() {
        return new ExposurePolicy(code, name, tenorDays, expiresAt, checksum, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}

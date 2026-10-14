package com.acme.finance.spendctl.spendlimit.overrideitem;

import com.acme.finance.kit.text.Text;

/** A manual spend limit preference. Its code is unique within a tenant. */
public final class ManualSpendLimitPreference {
    private String code;
    private String title;
    private final double fxRate;
    private String summary;
    private int expiresAt;
    private final String source;
    private final int attempts;
    private final String region;
    private ManualSpendLimitPreferenceStatus status;

    public ManualSpendLimitPreference(
            String code,
            String title,
            double fxRate,
            String summary,
            int expiresAt,
            String source,
            int attempts,
            String region,
            ManualSpendLimitPreferenceStatus status) {
        this.code = code;
        this.title = title;
        this.fxRate = fxRate;
        this.summary = summary;
        this.expiresAt = expiresAt;
        this.source = source;
        this.attempts = attempts;
        this.region = region;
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

    public double getFxRate() {
        return fxRate;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getSource() {
        return source;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getRegion() {
        return region;
    }

    public ManualSpendLimitPreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(ManualSpendLimitPreferenceStatus status) {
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

    public boolean canMoveTo(ManualSpendLimitPreferenceStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW, REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == ManualSpendLimitPreferenceStatus.RESOLVED || next == ManualSpendLimitPreferenceStatus.REOPENED;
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
                return next == ManualSpendLimitPreferenceStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(ManualSpendLimitPreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual spend limit preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "manual spend limit preference", code);
    }

    public double weightedValue() {
        return Math.round((fxRate - (double) attempts) * 100.0) / 100.0;
    }

    public ManualSpendLimitPreference copy() {
        return new ManualSpendLimitPreference(
                code,
                title,
                fxRate,
                summary,
                expiresAt,
                source,
                attempts,
                region,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}

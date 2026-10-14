package com.acme.finance.investor.distribution.target;

import com.acme.finance.kit.text.Text;

/** A seasonal distribution target as the distribution team keeps it. */
public final class SeasonalDistributionTarget {
    private final String code;
    private final String title;
    private final String currency;
    private final String glAccount;
    private final boolean archived;
    private final double taxRate;
    private int version;
    private final String segment;
    private final boolean visible;
    private final int tenorDays;
    private int endsAt;
    private SeasonalDistributionTargetStatus status;

    public SeasonalDistributionTarget(
            String code,
            String title,
            String currency,
            String glAccount,
            boolean archived,
            double taxRate,
            int version,
            String segment,
            boolean visible,
            int tenorDays,
            int endsAt,
            SeasonalDistributionTargetStatus status) {
        this.code = code;
        this.title = title;
        this.currency = currency;
        this.glAccount = glAccount;
        this.archived = archived;
        this.taxRate = taxRate;
        this.version = version;
        this.segment = segment;
        this.visible = visible;
        this.tenorDays = tenorDays;
        this.endsAt = endsAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getCurrency() {
        return currency;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getSegment() {
        return segment;
    }

    public boolean isVisible() {
        return visible;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public SeasonalDistributionTargetStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalDistributionTargetStatus status) {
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

    public boolean canMoveTo(SeasonalDistributionTargetStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == SeasonalDistributionTargetStatus.RUNNING || next == SeasonalDistributionTargetStatus.FAILED;
            }
            case RUNNING -> {
                return next == SeasonalDistributionTargetStatus.DONE || next == SeasonalDistributionTargetStatus.FAILED;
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

    public void moveTo(SeasonalDistributionTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal distribution target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "seasonal distribution target", code);
    }

    public double effectiveExposure() {
        return Math.round((double) endsAt * (double) tenorDays * 100.0) / 100.0;
    }

    public SeasonalDistributionTarget copy() {
        return new SeasonalDistributionTarget(
                code,
                title,
                currency,
                glAccount,
                archived,
                taxRate,
                version,
                segment,
                visible,
                tenorDays,
                endsAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}

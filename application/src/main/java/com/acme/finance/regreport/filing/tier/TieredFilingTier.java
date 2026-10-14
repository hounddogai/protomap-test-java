package com.acme.finance.regreport.filing.tier;

import com.acme.finance.kit.text.Text;

/** One tiered filing tier, with what the planners need to act on it. */
public final class TieredFilingTier {
    private final String code;
    private final String title;
    private final String name;
    private int revision;
    private final String fiscalPeriod;
    private final int graceDays;
    private final int durationMinutes;
    private final double principal;
    private final String notes;
    private final String description;
    private final double maximum;
    private TieredFilingTierStatus status;

    public TieredFilingTier(
            String code,
            String title,
            String name,
            int revision,
            String fiscalPeriod,
            int graceDays,
            int durationMinutes,
            double principal,
            String notes,
            String description,
            double maximum,
            TieredFilingTierStatus status) {
        this.code = code;
        this.title = title;
        this.name = name;
        this.revision = revision;
        this.fiscalPeriod = fiscalPeriod;
        this.graceDays = graceDays;
        this.durationMinutes = durationMinutes;
        this.principal = principal;
        this.notes = notes;
        this.description = description;
        this.maximum = maximum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getName() {
        return name;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public double getPrincipal() {
        return principal;
    }

    public String getNotes() {
        return notes;
    }

    public String getDescription() {
        return description;
    }

    public double getMaximum() {
        return maximum;
    }

    public TieredFilingTierStatus getStatus() {
        return status;
    }

    public void setStatus(TieredFilingTierStatus status) {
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

    public boolean canMoveTo(TieredFilingTierStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == TieredFilingTierStatus.WITHDRAWN;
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

    public void moveTo(TieredFilingTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered filing tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double effectiveLoad() {
        return Math.round(maximum * principal * 100.0) / 100.0;
    }

    public TieredFilingTier copy() {
        return new TieredFilingTier(
                code,
                title,
                name,
                revision,
                fiscalPeriod,
                graceDays,
                durationMinutes,
                principal,
                notes,
                description,
                maximum,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}

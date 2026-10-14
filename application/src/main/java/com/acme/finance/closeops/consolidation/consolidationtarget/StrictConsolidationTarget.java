package com.acme.finance.closeops.consolidation.consolidationtarget;

import com.acme.finance.kit.text.Text;

/** The record of a strict consolidation target and its current status. */
public final class StrictConsolidationTarget {
    private String code;
    private String name;
    private final double ratio;
    private final double margin;
    private int attempts;
    private String contactEmail;
    private final double fxRate;
    private final String timezone;
    private final String entityCode;
    private StrictConsolidationTargetStatus status;

    public StrictConsolidationTarget(
            String code,
            String name,
            double ratio,
            double margin,
            int attempts,
            String contactEmail,
            double fxRate,
            String timezone,
            String entityCode,
            StrictConsolidationTargetStatus status) {
        this.code = code;
        this.name = name;
        this.ratio = ratio;
        this.margin = margin;
        this.attempts = attempts;
        this.contactEmail = contactEmail;
        this.fxRate = fxRate;
        this.timezone = timezone;
        this.entityCode = entityCode;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getRatio() {
        return ratio;
    }

    public double getMargin() {
        return margin;
    }

    public int getAttempts() {
        return attempts;
    }

    public void setAttempts(int attempts) {
        this.attempts = attempts;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getTimezone() {
        return timezone;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public StrictConsolidationTargetStatus getStatus() {
        return status;
    }

    public void setStatus(StrictConsolidationTargetStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(StrictConsolidationTargetStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == StrictConsolidationTargetStatus.SUSPENDED;
            }
            case SUSPENDED -> {
                return next == StrictConsolidationTargetStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(StrictConsolidationTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict consolidation target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "strict consolidation target", code);
    }

    public double effectiveLoad() {
        return Math.round((double) attempts * fxRate * 100.0) / 100.0;
    }

    public StrictConsolidationTarget copy() {
        return new StrictConsolidationTarget(
                code,
                name,
                ratio,
                margin,
                attempts,
                contactEmail,
                fxRate,
                timezone,
                entityCode,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}

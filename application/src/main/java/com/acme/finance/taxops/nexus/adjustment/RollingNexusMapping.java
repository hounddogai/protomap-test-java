package com.acme.finance.taxops.nexus.adjustment;

import com.acme.finance.kit.text.Text;

/** One rolling nexus mapping, with what the planners need to act on it. */
public final class RollingNexusMapping {
    private final String code;
    private final String label;
    private final String unit;
    private final int tenorDays;
    private final String locale;
    private final String glAccount;
    private final String entityCode;
    private final int attempts;
    private RollingNexusMappingStatus status;

    public RollingNexusMapping(
            String code,
            String label,
            String unit,
            int tenorDays,
            String locale,
            String glAccount,
            String entityCode,
            int attempts,
            RollingNexusMappingStatus status) {
        this.code = code;
        this.label = label;
        this.unit = unit;
        this.tenorDays = tenorDays;
        this.locale = locale;
        this.glAccount = glAccount;
        this.entityCode = entityCode;
        this.attempts = attempts;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getUnit() {
        return unit;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getLocale() {
        return locale;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public int getAttempts() {
        return attempts;
    }

    public RollingNexusMappingStatus getStatus() {
        return status;
    }

    public void setStatus(RollingNexusMappingStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RollingNexusMappingStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == RollingNexusMappingStatus.PUBLISHED || next == RollingNexusMappingStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == RollingNexusMappingStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(RollingNexusMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling nexus mapping %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double projectedTotal() {
        return Math.round((double) tenorDays * (double) attempts * 100.0) / 100.0;
    }

    public RollingNexusMapping copy() {
        return new RollingNexusMapping(code, label, unit, tenorDays, locale, glAccount, entityCode, attempts, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}

package com.acme.finance.closeops.elimination.eliminationledger;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One elimination tier, with what the planners need to act on it. */
public final class EliminationTier {
    private String code;
    private String name;
    private final String ledgerCode;
    private final List<String> tags;
    private String unit;
    private final int durationMinutes;
    private final String region;
    private double maximum;
    private EliminationTierStatus status;

    public EliminationTier(
            String code,
            String name,
            String ledgerCode,
            List<String> tags,
            String unit,
            int durationMinutes,
            String region,
            double maximum,
            EliminationTierStatus status) {
        this.code = code;
        this.name = name;
        this.ledgerCode = ledgerCode;
        this.tags = tags;
        this.unit = unit;
        this.durationMinutes = durationMinutes;
        this.region = region;
        this.maximum = maximum;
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

    public String getLedgerCode() {
        return ledgerCode;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getRegion() {
        return region;
    }

    public double getMaximum() {
        return maximum;
    }

    public void setMaximum(double maximum) {
        this.maximum = maximum;
    }

    public EliminationTierStatus getStatus() {
        return status;
    }

    public void setStatus(EliminationTierStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(EliminationTierStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == EliminationTierStatus.IN_PROGRESS || next == EliminationTierStatus.CANCELLED;
            }
            case SCHEDULED -> {
                return next == EliminationTierStatus.IN_PROGRESS;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == EliminationTierStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(EliminationTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("elimination tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double effectiveValue() {
        return Math.round(((double) durationMinutes + maximum) * 100.0) / 100.0;
    }

    public EliminationTier copy() {
        return new EliminationTier(code, name, ledgerCode, tags, unit, durationMinutes, region, maximum, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}

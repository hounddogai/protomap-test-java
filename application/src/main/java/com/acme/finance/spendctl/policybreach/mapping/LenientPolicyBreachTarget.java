package com.acme.finance.spendctl.policybreach.mapping;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a lenient policy breach target and its current status. */
public final class LenientPolicyBreachTarget {
    private String code;
    private final String name;
    private final double fxRate;
    private final List<String> tags;
    private final String unit;
    private final String title;
    private int attempts;
    private int revision;
    private LenientPolicyBreachTargetStatus status;

    public LenientPolicyBreachTarget(
            String code,
            String name,
            double fxRate,
            List<String> tags,
            String unit,
            String title,
            int attempts,
            int revision,
            LenientPolicyBreachTargetStatus status) {
        this.code = code;
        this.name = name;
        this.fxRate = fxRate;
        this.tags = tags;
        this.unit = unit;
        this.title = title;
        this.attempts = attempts;
        this.revision = revision;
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

    public double getFxRate() {
        return fxRate;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getUnit() {
        return unit;
    }

    public String getTitle() {
        return title;
    }

    public int getAttempts() {
        return attempts;
    }

    public void setAttempts(int attempts) {
        this.attempts = attempts;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public LenientPolicyBreachTargetStatus getStatus() {
        return status;
    }

    public void setStatus(LenientPolicyBreachTargetStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LenientPolicyBreachTargetStatus next) {
        switch (status) {
            case IDLE -> {
                return next == LenientPolicyBreachTargetStatus.WARMING || next == LenientPolicyBreachTargetStatus.DRAINING;
            }
            case WARMING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == LenientPolicyBreachTargetStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(LenientPolicyBreachTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient policy breach target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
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

    public double adjustedVolume() {
        return Math.round(fxRate * (double) revision * 100.0) / 100.0;
    }

    public LenientPolicyBreachTarget copy() {
        return new LenientPolicyBreachTarget(code, name, fxRate, tags, unit, title, attempts, revision, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}

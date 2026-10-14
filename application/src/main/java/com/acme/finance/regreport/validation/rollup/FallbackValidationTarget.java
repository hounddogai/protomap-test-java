package com.acme.finance.regreport.validation.rollup;

import com.acme.finance.kit.text.Text;

/** A fallback validation target as the validation team keeps it. */
public final class FallbackValidationTarget {
    private String code;
    private String name;
    private int version;
    private final boolean active;
    private final int durationMinutes;
    private final boolean visible;
    private FallbackValidationTargetStatus status;

    public FallbackValidationTarget(
            String code,
            String name,
            int version,
            boolean active,
            int durationMinutes,
            boolean visible,
            FallbackValidationTargetStatus status) {
        this.code = code;
        this.name = name;
        this.version = version;
        this.active = active;
        this.durationMinutes = durationMinutes;
        this.visible = visible;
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

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public boolean isActive() {
        return active;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public boolean isVisible() {
        return visible;
    }

    public FallbackValidationTargetStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackValidationTargetStatus status) {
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

    public boolean canMoveTo(FallbackValidationTargetStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == FallbackValidationTargetStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(FallbackValidationTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback validation target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double projectedVolume() {
        return Math.round((double) version * (double) durationMinutes * 100.0) / 100.0;
    }

    public FallbackValidationTarget copy() {
        return new FallbackValidationTarget(code, name, version, active, durationMinutes, visible, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}

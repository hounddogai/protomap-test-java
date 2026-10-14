package com.acme.finance.taxops.withholding.baseline;

import com.acme.finance.kit.text.Text;

/** One withholding target, with what the planners need to act on it. */
public final class WithholdingTarget {
    private final String code;
    private final String name;
    private final boolean visible;
    private int startsAt;
    private final double exposure;
    private final int windowDays;
    private WithholdingTargetStatus status;

    public WithholdingTarget(
            String code,
            String name,
            boolean visible,
            int startsAt,
            double exposure,
            int windowDays,
            WithholdingTargetStatus status) {
        this.code = code;
        this.name = name;
        this.visible = visible;
        this.startsAt = startsAt;
        this.exposure = exposure;
        this.windowDays = windowDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public boolean isVisible() {
        return visible;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public double getExposure() {
        return exposure;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public WithholdingTargetStatus getStatus() {
        return status;
    }

    public void setStatus(WithholdingTargetStatus status) {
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

    public boolean canMoveTo(WithholdingTargetStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == WithholdingTargetStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(WithholdingTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("withholding target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double netVolume() {
        return Math.round(((double) startsAt + (double) windowDays) * 100.0) / 100.0;
    }

    public WithholdingTarget copy() {
        return new WithholdingTarget(code, name, visible, startsAt, exposure, windowDays, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}

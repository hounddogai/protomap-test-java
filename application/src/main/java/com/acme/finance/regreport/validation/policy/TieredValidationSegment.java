package com.acme.finance.regreport.validation.policy;

import com.acme.finance.kit.text.Text;

/** One tiered validation segment, with what the planners need to act on it. */
public final class TieredValidationSegment {
    private final String code;
    private String name;
    private final double principal;
    private final double ceiling;
    private double ratio;
    private final boolean active;
    private int endsAt;
    private final int graceDays;
    private final double margin;
    private final boolean pinned;
    private TieredValidationSegmentStatus status;

    public TieredValidationSegment(
            String code,
            String name,
            double principal,
            double ceiling,
            double ratio,
            boolean active,
            int endsAt,
            int graceDays,
            double margin,
            boolean pinned,
            TieredValidationSegmentStatus status) {
        this.code = code;
        this.name = name;
        this.principal = principal;
        this.ceiling = ceiling;
        this.ratio = ratio;
        this.active = active;
        this.endsAt = endsAt;
        this.graceDays = graceDays;
        this.margin = margin;
        this.pinned = pinned;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrincipal() {
        return principal;
    }

    public double getCeiling() {
        return ceiling;
    }

    public double getRatio() {
        return ratio;
    }

    public void setRatio(double ratio) {
        this.ratio = ratio;
    }

    public boolean isActive() {
        return active;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public double getMargin() {
        return margin;
    }

    public boolean isPinned() {
        return pinned;
    }

    public TieredValidationSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(TieredValidationSegmentStatus status) {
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

    public boolean canMoveTo(TieredValidationSegmentStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == TieredValidationSegmentStatus.REJECTED;
            }
            case APPROVED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(TieredValidationSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered validation segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double netVolume() {
        return Math.round(((double) endsAt - ceiling) * 100.0) / 100.0;
    }

    public TieredValidationSegment copy() {
        return new TieredValidationSegment(
                code,
                name,
                principal,
                ceiling,
                ratio,
                active,
                endsAt,
                graceDays,
                margin,
                pinned,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}

package com.acme.finance.closeops.elimination.slot;

import com.acme.finance.kit.text.Text;

/** One strict elimination target, with what the planners need to act on it. */
public final class StrictEliminationTarget {
    private final String code;
    private final String title;
    private final int graceDays;
    private final double fxRate;
    private final String unit;
    private final int windowDays;
    private final String costCenter;
    private final int quantity;
    private int endsAt;
    private int revision;
    private StrictEliminationTargetStatus status;

    public StrictEliminationTarget(
            String code,
            String title,
            int graceDays,
            double fxRate,
            String unit,
            int windowDays,
            String costCenter,
            int quantity,
            int endsAt,
            int revision,
            StrictEliminationTargetStatus status) {
        this.code = code;
        this.title = title;
        this.graceDays = graceDays;
        this.fxRate = fxRate;
        this.unit = unit;
        this.windowDays = windowDays;
        this.costCenter = costCenter;
        this.quantity = quantity;
        this.endsAt = endsAt;
        this.revision = revision;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getUnit() {
        return unit;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public StrictEliminationTargetStatus getStatus() {
        return status;
    }

    public void setStatus(StrictEliminationTargetStatus status) {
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

    public boolean canMoveTo(StrictEliminationTargetStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == StrictEliminationTargetStatus.REJECTED || next == StrictEliminationTargetStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == StrictEliminationTargetStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(StrictEliminationTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict elimination target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double weightedVolume() {
        return Math.round(((double) graceDays - (double) endsAt) * 100.0) / 100.0;
    }

    public StrictEliminationTarget copy() {
        return new StrictEliminationTarget(
                code,
                title,
                graceDays,
                fxRate,
                unit,
                windowDays,
                costCenter,
                quantity,
                endsAt,
                revision,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}

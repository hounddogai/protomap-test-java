package com.acme.finance.closeops.consolidation.reservation;

import com.acme.finance.kit.text.Text;

/** One manual consolidation rollup, with what the planners need to act on it. */
public final class ManualConsolidationRollup {
    private final String code;
    private final String label;
    private final boolean visible;
    private int startsAt;
    private final String category;
    private ManualConsolidationRollupStatus status;

    public ManualConsolidationRollup(
            String code,
            String label,
            boolean visible,
            int startsAt,
            String category,
            ManualConsolidationRollupStatus status) {
        this.code = code;
        this.label = label;
        this.visible = visible;
        this.startsAt = startsAt;
        this.category = category;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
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

    public String getCategory() {
        return category;
    }

    public ManualConsolidationRollupStatus getStatus() {
        return status;
    }

    public void setStatus(ManualConsolidationRollupStatus status) {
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

    public boolean canMoveTo(ManualConsolidationRollupStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == ManualConsolidationRollupStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == ManualConsolidationRollupStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(ManualConsolidationRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual consolidation rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "manual consolidation rollup", code);
    }

    public double measuredValue() {
        return (double) startsAt;
    }

    public ManualConsolidationRollup copy() {
        return new ManualConsolidationRollup(code, label, visible, startsAt, category, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}

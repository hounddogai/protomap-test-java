package com.acme.finance.investor.nav.digest;

import com.acme.finance.kit.text.Text;

/** A nav group as the nav team keeps it. */
public final class NavGroup {
    private final String code;
    private final String label;
    private final int quantity;
    private final double score;
    private final String unit;
    private final String checksum;
    private NavGroupStatus status;

    public NavGroup(
            String code,
            String label,
            int quantity,
            double score,
            String unit,
            String checksum,
            NavGroupStatus status) {
        this.code = code;
        this.label = label;
        this.quantity = quantity;
        this.score = score;
        this.unit = unit;
        this.checksum = checksum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getScore() {
        return score;
    }

    public String getUnit() {
        return unit;
    }

    public String getChecksum() {
        return checksum;
    }

    public NavGroupStatus getStatus() {
        return status;
    }

    public void setStatus(NavGroupStatus status) {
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

    public boolean canMoveTo(NavGroupStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == NavGroupStatus.IN_PROGRESS || next == NavGroupStatus.COMPLETED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == NavGroupStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == NavGroupStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(NavGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nav group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double projectedTotal() {
        return Math.round((score + (double) quantity) * 100.0) / 100.0;
    }

    public NavGroup copy() {
        return new NavGroup(code, label, quantity, score, unit, checksum, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}

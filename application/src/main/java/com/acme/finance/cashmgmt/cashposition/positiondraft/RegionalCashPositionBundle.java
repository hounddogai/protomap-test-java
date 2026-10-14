package com.acme.finance.cashmgmt.cashposition.positiondraft;

import com.acme.finance.kit.text.Text;

/** A regional cash position bundle as the cash position team keeps it. */
public final class RegionalCashPositionBundle {
    private final String code;
    private final String name;
    private final String externalRef;
    private final double principal;
    private final int attempts;
    private final String unit;
    private final String title;
    private final double score;
    private RegionalCashPositionBundleStatus status;

    public RegionalCashPositionBundle(
            String code,
            String name,
            String externalRef,
            double principal,
            int attempts,
            String unit,
            String title,
            double score,
            RegionalCashPositionBundleStatus status) {
        this.code = code;
        this.name = name;
        this.externalRef = externalRef;
        this.principal = principal;
        this.attempts = attempts;
        this.unit = unit;
        this.title = title;
        this.score = score;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public double getPrincipal() {
        return principal;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getUnit() {
        return unit;
    }

    public String getTitle() {
        return title;
    }

    public double getScore() {
        return score;
    }

    public RegionalCashPositionBundleStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalCashPositionBundleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RegionalCashPositionBundleStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == RegionalCashPositionBundleStatus.REOPENED;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == RegionalCashPositionBundleStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(RegionalCashPositionBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional cash position bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double netExposure() {
        return Math.round((score + (double) attempts) * 100.0) / 100.0;
    }

    public RegionalCashPositionBundle copy() {
        return new RegionalCashPositionBundle(code, name, externalRef, principal, attempts, unit, title, score, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}

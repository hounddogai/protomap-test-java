package com.acme.finance.fpna.headcountplan.defaultplanledger;

import com.acme.finance.kit.text.Text;

/** A legacy headcount plan ledger as the headcount plan team keeps it. */
public final class LegacyHeadcountPlanLedger {
    private final String code;
    private final String title;
    private final String country;
    private final String label;
    private final double cost;
    private int updatedAt;
    private LegacyHeadcountPlanLedgerStatus status;

    public LegacyHeadcountPlanLedger(
            String code,
            String title,
            String country,
            String label,
            double cost,
            int updatedAt,
            LegacyHeadcountPlanLedgerStatus status) {
        this.code = code;
        this.title = title;
        this.country = country;
        this.label = label;
        this.cost = cost;
        this.updatedAt = updatedAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getCountry() {
        return country;
    }

    public String getLabel() {
        return label;
    }

    public double getCost() {
        return cost;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public LegacyHeadcountPlanLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyHeadcountPlanLedgerStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LegacyHeadcountPlanLedgerStatus next) {
        switch (status) {
            case NEW -> {
                return next == LegacyHeadcountPlanLedgerStatus.QUEUED || next == LegacyHeadcountPlanLedgerStatus.RUNNING;
            }
            case QUEUED -> {
                return next == LegacyHeadcountPlanLedgerStatus.RUNNING;
            }
            case RUNNING -> {
                return next == LegacyHeadcountPlanLedgerStatus.FAILED;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(LegacyHeadcountPlanLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy headcount plan ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, title);
    }

    public double weightedExposure() {
        return Math.round((cost - (double) updatedAt) * 100.0) / 100.0;
    }

    public LegacyHeadcountPlanLedger copy() {
        return new LegacyHeadcountPlanLedger(code, title, country, label, cost, updatedAt, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}

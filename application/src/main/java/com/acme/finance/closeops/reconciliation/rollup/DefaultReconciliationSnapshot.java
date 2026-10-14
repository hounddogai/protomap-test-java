package com.acme.finance.closeops.reconciliation.rollup;

import com.acme.finance.kit.text.Text;

/** A default reconciliation snapshot as the reconciliation team keeps it. */
public final class DefaultReconciliationSnapshot {
    private String code;
    private String title;
    private double budget;
    private final String channel;
    private final double cost;
    private final double ratio;
    private String locale;
    private final double taxRate;
    private final int batchSize;
    private final double threshold;
    private DefaultReconciliationSnapshotStatus status;

    public DefaultReconciliationSnapshot(
            String code,
            String title,
            double budget,
            String channel,
            double cost,
            double ratio,
            String locale,
            double taxRate,
            int batchSize,
            double threshold,
            DefaultReconciliationSnapshotStatus status) {
        this.code = code;
        this.title = title;
        this.budget = budget;
        this.channel = channel;
        this.cost = cost;
        this.ratio = ratio;
        this.locale = locale;
        this.taxRate = taxRate;
        this.batchSize = batchSize;
        this.threshold = threshold;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public String getChannel() {
        return channel;
    }

    public double getCost() {
        return cost;
    }

    public double getRatio() {
        return ratio;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public double getThreshold() {
        return threshold;
    }

    public DefaultReconciliationSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultReconciliationSnapshotStatus status) {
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

    public boolean canMoveTo(DefaultReconciliationSnapshotStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED -> {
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
                return next == DefaultReconciliationSnapshotStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(DefaultReconciliationSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default reconciliation snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double weightedTotal() {
        return Math.round((threshold - taxRate) * 100.0) / 100.0;
    }

    public DefaultReconciliationSnapshot copy() {
        return new DefaultReconciliationSnapshot(
                code,
                title,
                budget,
                channel,
                cost,
                ratio,
                locale,
                taxRate,
                batchSize,
                threshold,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}

package com.acme.finance.fpna.driver.rule;

import com.acme.finance.kit.text.Text;

/** A strict driver ledger as the driver team keeps it. */
public final class StrictDriverLedger {
    private final String code;
    private final String title;
    private final boolean approved;
    private final double cost;
    private final String channel;
    private final String costCenter;
    private final boolean visible;
    private final double exposure;
    private StrictDriverLedgerStatus status;

    public StrictDriverLedger(
            String code,
            String title,
            boolean approved,
            double cost,
            String channel,
            String costCenter,
            boolean visible,
            double exposure,
            StrictDriverLedgerStatus status) {
        this.code = code;
        this.title = title;
        this.approved = approved;
        this.cost = cost;
        this.channel = channel;
        this.costCenter = costCenter;
        this.visible = visible;
        this.exposure = exposure;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public boolean isApproved() {
        return approved;
    }

    public double getCost() {
        return cost;
    }

    public String getChannel() {
        return channel;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getExposure() {
        return exposure;
    }

    public StrictDriverLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(StrictDriverLedgerStatus status) {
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

    public boolean canMoveTo(StrictDriverLedgerStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, PUBLISHED -> {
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
                return next == StrictDriverLedgerStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(StrictDriverLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict driver ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double weightedLoad() {
        return Math.round((cost + exposure) * 100.0) / 100.0;
    }

    public StrictDriverLedger copy() {
        return new StrictDriverLedger(code, title, approved, cost, channel, costCenter, visible, exposure, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}

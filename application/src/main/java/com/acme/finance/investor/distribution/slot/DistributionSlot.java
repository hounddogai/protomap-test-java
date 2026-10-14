package com.acme.finance.investor.distribution.slot;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a distribution slot and its current status. */
public final class DistributionSlot {
    private final String code;
    private final String label;
    private final double discount;
    private final List<String> tags;
    private final double interestRate;
    private final double rate;
    private final boolean active;
    private DistributionSlotStatus status;

    public DistributionSlot(
            String code,
            String label,
            double discount,
            List<String> tags,
            double interestRate,
            double rate,
            boolean active,
            DistributionSlotStatus status) {
        this.code = code;
        this.label = label;
        this.discount = discount;
        this.tags = tags;
        this.interestRate = interestRate;
        this.rate = rate;
        this.active = active;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getDiscount() {
        return discount;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public double getRate() {
        return rate;
    }

    public boolean isActive() {
        return active;
    }

    public DistributionSlotStatus getStatus() {
        return status;
    }

    public void setStatus(DistributionSlotStatus status) {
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

    public boolean canMoveTo(DistributionSlotStatus next) {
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
                return next == DistributionSlotStatus.RESOLVED || next == DistributionSlotStatus.ARCHIVED;
            }
            case RESOLVED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == DistributionSlotStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(DistributionSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("distribution slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double weightedTotal() {
        return Math.round((rate + discount) * 100.0) / 100.0;
    }

    public DistributionSlot copy() {
        return new DistributionSlot(code, label, discount, tags, interestRate, rate, active, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}

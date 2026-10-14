package com.acme.finance.spendctl.approvalchain.overrideitem;

import com.acme.finance.kit.text.Text;

/** The record of a approval chain preference and its current status. */
public final class ApprovalChainPreference {
    private String code;
    private String name;
    private final double maximum;
    private int sequence;
    private final boolean pinned;
    private final String locale;
    private final int valueDate;
    private final boolean active;
    private final double weight;
    private final double budget;
    private final double threshold;
    private ApprovalChainPreferenceStatus status;

    public ApprovalChainPreference(
            String code,
            String name,
            double maximum,
            int sequence,
            boolean pinned,
            String locale,
            int valueDate,
            boolean active,
            double weight,
            double budget,
            double threshold,
            ApprovalChainPreferenceStatus status) {
        this.code = code;
        this.name = name;
        this.maximum = maximum;
        this.sequence = sequence;
        this.pinned = pinned;
        this.locale = locale;
        this.valueDate = valueDate;
        this.active = active;
        this.weight = weight;
        this.budget = budget;
        this.threshold = threshold;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getMaximum() {
        return maximum;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getLocale() {
        return locale;
    }

    public int getValueDate() {
        return valueDate;
    }

    public boolean isActive() {
        return active;
    }

    public double getWeight() {
        return weight;
    }

    public double getBudget() {
        return budget;
    }

    public double getThreshold() {
        return threshold;
    }

    public ApprovalChainPreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(ApprovalChainPreferenceStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ApprovalChainPreferenceStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == ApprovalChainPreferenceStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(ApprovalChainPreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("approval chain preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "approval chain preference", code);
    }

    public double adjustedVolume() {
        return Math.round(((double) sequence + maximum) * 100.0) / 100.0;
    }

    public ApprovalChainPreference copy() {
        return new ApprovalChainPreference(
                code,
                name,
                maximum,
                sequence,
                pinned,
                locale,
                valueDate,
                active,
                weight,
                budget,
                threshold,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}

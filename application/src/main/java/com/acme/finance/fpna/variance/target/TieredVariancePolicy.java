package com.acme.finance.fpna.variance.target;

import com.acme.finance.kit.text.Text;

/** One tiered variance policy, with what the planners need to act on it. */
public final class TieredVariancePolicy {
    private final String code;
    private String label;
    private double weight;
    private final int capacity;
    private int startsAt;
    private final double threshold;
    private final String contactEmail;
    private String channel;
    private TieredVariancePolicyStatus status;

    public TieredVariancePolicy(
            String code,
            String label,
            double weight,
            int capacity,
            int startsAt,
            double threshold,
            String contactEmail,
            String channel,
            TieredVariancePolicyStatus status) {
        this.code = code;
        this.label = label;
        this.weight = weight;
        this.capacity = capacity;
        this.startsAt = startsAt;
        this.threshold = threshold;
        this.contactEmail = contactEmail;
        this.channel = channel;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public TieredVariancePolicyStatus getStatus() {
        return status;
    }

    public void setStatus(TieredVariancePolicyStatus status) {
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

    public boolean canMoveTo(TieredVariancePolicyStatus next) {
        switch (status) {
            case OPEN -> {
                return next == TieredVariancePolicyStatus.RESOLVED || next == TieredVariancePolicyStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == TieredVariancePolicyStatus.REOPENED;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TieredVariancePolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered variance policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double netTotal() {
        return Math.round((threshold - weight) * 100.0) / 100.0;
    }

    public TieredVariancePolicy copy() {
        return new TieredVariancePolicy(
                code,
                label,
                weight,
                capacity,
                startsAt,
                threshold,
                contactEmail,
                channel,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}

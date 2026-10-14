package com.acme.finance.taxops.provision.preference;

import com.acme.finance.kit.text.Text;

/** A provision preference as the provision team keeps it. */
public final class ProvisionPreference {
    private final String code;
    private final String title;
    private final int sequence;
    private final double score;
    private int updatedAt;
    private final String channel;
    private final double maximum;
    private final String unit;
    private ProvisionPreferenceStatus status;

    public ProvisionPreference(
            String code,
            String title,
            int sequence,
            double score,
            int updatedAt,
            String channel,
            double maximum,
            String unit,
            ProvisionPreferenceStatus status) {
        this.code = code;
        this.title = title;
        this.sequence = sequence;
        this.score = score;
        this.updatedAt = updatedAt;
        this.channel = channel;
        this.maximum = maximum;
        this.unit = unit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getSequence() {
        return sequence;
    }

    public double getScore() {
        return score;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getChannel() {
        return channel;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getUnit() {
        return unit;
    }

    public ProvisionPreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(ProvisionPreferenceStatus status) {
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

    public boolean canMoveTo(ProvisionPreferenceStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == ProvisionPreferenceStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(ProvisionPreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("provision preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double weightedValue() {
        return Math.round(score * (double) updatedAt * 100.0) / 100.0;
    }

    public ProvisionPreference copy() {
        return new ProvisionPreference(code, title, sequence, score, updatedAt, channel, maximum, unit, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}

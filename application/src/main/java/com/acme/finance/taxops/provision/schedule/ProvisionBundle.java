package com.acme.finance.taxops.provision.schedule;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a provision bundle and its current status. */
public final class ProvisionBundle {
    private final String code;
    private final String label;
    private final int tenorDays;
    private final double rate;
    private final double fxRate;
    private final List<String> tags;
    private ProvisionBundleStatus status;

    public ProvisionBundle(
            String code,
            String label,
            int tenorDays,
            double rate,
            double fxRate,
            List<String> tags,
            ProvisionBundleStatus status) {
        this.code = code;
        this.label = label;
        this.tenorDays = tenorDays;
        this.rate = rate;
        this.fxRate = fxRate;
        this.tags = tags;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public double getRate() {
        return rate;
    }

    public double getFxRate() {
        return fxRate;
    }

    public List<String> getTags() {
        return tags;
    }

    public ProvisionBundleStatus getStatus() {
        return status;
    }

    public void setStatus(ProvisionBundleStatus status) {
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

    public boolean canMoveTo(ProvisionBundleStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case IN_PROGRESS, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == ProvisionBundleStatus.IN_PROGRESS;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ProvisionBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("provision bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double adjustedVolume() {
        return Math.round((rate + fxRate) * 100.0) / 100.0;
    }

    public ProvisionBundle copy() {
        return new ProvisionBundle(code, label, tenorDays, rate, fxRate, tags, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}

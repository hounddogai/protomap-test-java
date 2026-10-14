package com.acme.finance.spendctl.policybreach.breachwindow;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One strict policy breach window, with what the planners need to act on it. */
public final class StrictPolicyBreachWindow {
    private String code;
    private String name;
    private final int sequence;
    private final String source;
    private final int retries;
    private final List<String> tags;
    private int revision;
    private final boolean pinned;
    private double rate;
    private final double taxRate;
    private String country;
    private StrictPolicyBreachWindowStatus status;

    public StrictPolicyBreachWindow(
            String code,
            String name,
            int sequence,
            String source,
            int retries,
            List<String> tags,
            int revision,
            boolean pinned,
            double rate,
            double taxRate,
            String country,
            StrictPolicyBreachWindowStatus status) {
        this.code = code;
        this.name = name;
        this.sequence = sequence;
        this.source = source;
        this.retries = retries;
        this.tags = tags;
        this.revision = revision;
        this.pinned = pinned;
        this.rate = rate;
        this.taxRate = taxRate;
        this.country = country;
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

    public int getSequence() {
        return sequence;
    }

    public String getSource() {
        return source;
    }

    public int getRetries() {
        return retries;
    }

    public List<String> getTags() {
        return tags;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public boolean isPinned() {
        return pinned;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public StrictPolicyBreachWindowStatus getStatus() {
        return status;
    }

    public void setStatus(StrictPolicyBreachWindowStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(StrictPolicyBreachWindowStatus next) {
        switch (status) {
            case IDLE -> {
                return next == StrictPolicyBreachWindowStatus.WARMING;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == StrictPolicyBreachWindowStatus.DRAINING;
            }
            case DRAINING -> {
                return next == StrictPolicyBreachWindowStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(StrictPolicyBreachWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict policy breach window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "strict policy breach window", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double weightedExposure() {
        return Math.round((rate + (double) sequence) * 100.0) / 100.0;
    }

    public StrictPolicyBreachWindow copy() {
        return new StrictPolicyBreachWindow(
                code,
                name,
                sequence,
                source,
                retries,
                tags,
                revision,
                pinned,
                rate,
                taxRate,
                country,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}

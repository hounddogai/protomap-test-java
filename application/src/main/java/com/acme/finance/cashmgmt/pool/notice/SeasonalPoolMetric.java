package com.acme.finance.cashmgmt.pool.notice;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One seasonal pool metric, with what the planners need to act on it. */
public final class SeasonalPoolMetric {
    private final String code;
    private String label;
    private final List<String> tags;
    private String channel;
    private final int valueDate;
    private final double ratio;
    private final String ledgerCode;
    private final String glAccount;
    private final double cost;
    private double margin;
    private SeasonalPoolMetricStatus status;

    public SeasonalPoolMetric(
            String code,
            String label,
            List<String> tags,
            String channel,
            int valueDate,
            double ratio,
            String ledgerCode,
            String glAccount,
            double cost,
            double margin,
            SeasonalPoolMetricStatus status) {
        this.code = code;
        this.label = label;
        this.tags = tags;
        this.channel = channel;
        this.valueDate = valueDate;
        this.ratio = ratio;
        this.ledgerCode = ledgerCode;
        this.glAccount = glAccount;
        this.cost = cost;
        this.margin = margin;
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

    public List<String> getTags() {
        return tags;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public int getValueDate() {
        return valueDate;
    }

    public double getRatio() {
        return ratio;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public double getCost() {
        return cost;
    }

    public double getMargin() {
        return margin;
    }

    public void setMargin(double margin) {
        this.margin = margin;
    }

    public SeasonalPoolMetricStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalPoolMetricStatus status) {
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

    public boolean canMoveTo(SeasonalPoolMetricStatus next) {
        switch (status) {
            case NEW -> {
                return next == SeasonalPoolMetricStatus.DONE;
            }
            case QUEUED -> {
                return next == SeasonalPoolMetricStatus.DONE || next == SeasonalPoolMetricStatus.FAILED;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(SeasonalPoolMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal pool metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "seasonal pool metric", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double weightedVolume() {
        return Math.round(((double) valueDate + ratio) * 100.0) / 100.0;
    }

    public SeasonalPoolMetric copy() {
        return new SeasonalPoolMetric(
                code,
                label,
                tags,
                channel,
                valueDate,
                ratio,
                ledgerCode,
                glAccount,
                cost,
                margin,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}

package com.acme.finance.investor.commitment.milestone;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One commitment metric, with what the planners need to act on it. */
public final class CommitmentMetric {
    private final String code;
    private final String title;
    private final Map<String, String> attributes;
    private final double fxRate;
    private final String externalRef;
    private final double amount;
    private final double ratio;
    private final String counterparty;
    private int createdAt;
    private int revision;
    private final int quantity;
    private CommitmentMetricStatus status;

    public CommitmentMetric(
            String code,
            String title,
            Map<String, String> attributes,
            double fxRate,
            String externalRef,
            double amount,
            double ratio,
            String counterparty,
            int createdAt,
            int revision,
            int quantity,
            CommitmentMetricStatus status) {
        this.code = code;
        this.title = title;
        this.attributes = attributes;
        this.fxRate = fxRate;
        this.externalRef = externalRef;
        this.amount = amount;
        this.ratio = ratio;
        this.counterparty = counterparty;
        this.createdAt = createdAt;
        this.revision = revision;
        this.quantity = quantity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public double getAmount() {
        return amount;
    }

    public double getRatio() {
        return ratio;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public int getQuantity() {
        return quantity;
    }

    public CommitmentMetricStatus getStatus() {
        return status;
    }

    public void setStatus(CommitmentMetricStatus status) {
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

    public boolean canMoveTo(CommitmentMetricStatus next) {
        switch (status) {
            case CREATED -> {
                return next == CommitmentMetricStatus.VALIDATED;
            }
            case VALIDATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == CommitmentMetricStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(CommitmentMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("commitment metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "commitment metric", code);
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double adjustedVolume() {
        return Math.round((double) createdAt * fxRate * 100.0) / 100.0;
    }

    public CommitmentMetric copy() {
        return new CommitmentMetric(
                code,
                title,
                attributes,
                fxRate,
                externalRef,
                amount,
                ratio,
                counterparty,
                createdAt,
                revision,
                quantity,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}

package com.acme.finance.taxops.provision.recorditem;

import com.acme.finance.kit.text.Text;

/** A provision summary as the provision team keeps it. */
public final class ProvisionSummary {
    private String code;
    private final String title;
    private final double score;
    private final String label;
    private String costCenter;
    private final boolean pinned;
    private final int capacity;
    private ProvisionSummaryStatus status;

    public ProvisionSummary(
            String code,
            String title,
            double score,
            String label,
            String costCenter,
            boolean pinned,
            int capacity,
            ProvisionSummaryStatus status) {
        this.code = code;
        this.title = title;
        this.score = score;
        this.label = label;
        this.costCenter = costCenter;
        this.pinned = pinned;
        this.capacity = capacity;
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

    public double getScore() {
        return score;
    }

    public String getLabel() {
        return label;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public boolean isPinned() {
        return pinned;
    }

    public int getCapacity() {
        return capacity;
    }

    public ProvisionSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(ProvisionSummaryStatus status) {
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

    public boolean canMoveTo(ProvisionSummaryStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == ProvisionSummaryStatus.APPROVED || next == ProvisionSummaryStatus.WITHDRAWN;
            }
            case APPROVED -> {
                return next == ProvisionSummaryStatus.REJECTED;
            }
            case REJECTED -> {
                return next == ProvisionSummaryStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(ProvisionSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("provision summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "provision summary", code);
    }

    public double adjustedVolume() {
        return Math.round((score - (double) capacity) * 100.0) / 100.0;
    }

    public ProvisionSummary copy() {
        return new ProvisionSummary(code, title, score, label, costCenter, pinned, capacity, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}

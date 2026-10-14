package com.acme.finance.fpna.allocation.bundle;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A strict allocation manifest as the allocation team keeps it. */
public final class StrictAllocationManifest {
    private String code;
    private String label;
    private final double taxRate;
    private String summary;
    private double amount;
    private final int graceDays;
    private int updatedAt;
    private String costCenter;
    private final int sequence;
    private final List<String> tags;
    private final double approvalLimit;
    private StrictAllocationManifestStatus status;

    public StrictAllocationManifest(
            String code,
            String label,
            double taxRate,
            String summary,
            double amount,
            int graceDays,
            int updatedAt,
            String costCenter,
            int sequence,
            List<String> tags,
            double approvalLimit,
            StrictAllocationManifestStatus status) {
        this.code = code;
        this.label = label;
        this.taxRate = taxRate;
        this.summary = summary;
        this.amount = amount;
        this.graceDays = graceDays;
        this.updatedAt = updatedAt;
        this.costCenter = costCenter;
        this.sequence = sequence;
        this.tags = tags;
        this.approvalLimit = approvalLimit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public int getSequence() {
        return sequence;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public StrictAllocationManifestStatus getStatus() {
        return status;
    }

    public void setStatus(StrictAllocationManifestStatus status) {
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

    public boolean canMoveTo(StrictAllocationManifestStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED, IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == StrictAllocationManifestStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == StrictAllocationManifestStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(StrictAllocationManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict allocation manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double adjustedTotal() {
        return Math.round(((double) sequence + (double) graceDays) * 100.0) / 100.0;
    }

    public StrictAllocationManifest copy() {
        return new StrictAllocationManifest(
                code,
                label,
                taxRate,
                summary,
                amount,
                graceDays,
                updatedAt,
                costCenter,
                sequence,
                tags,
                approvalLimit,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}

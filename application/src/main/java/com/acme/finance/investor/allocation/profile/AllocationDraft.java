package com.acme.finance.investor.allocation.profile;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A allocation draft as the allocation team keeps it. */
public final class AllocationDraft {
    private final String code;
    private String label;
    private String region;
    private final List<String> tags;
    private double fxRate;
    private final int sequence;
    private final String segment;
    private int tenorDays;
    private final double amount;
    private AllocationDraftStatus status;

    public AllocationDraft(
            String code,
            String label,
            String region,
            List<String> tags,
            double fxRate,
            int sequence,
            String segment,
            int tenorDays,
            double amount,
            AllocationDraftStatus status) {
        this.code = code;
        this.label = label;
        this.region = region;
        this.tags = tags;
        this.fxRate = fxRate;
        this.sequence = sequence;
        this.segment = segment;
        this.tenorDays = tenorDays;
        this.amount = amount;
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

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getFxRate() {
        return fxRate;
    }

    public void setFxRate(double fxRate) {
        this.fxRate = fxRate;
    }

    public int getSequence() {
        return sequence;
    }

    public String getSegment() {
        return segment;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public double getAmount() {
        return amount;
    }

    public AllocationDraftStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationDraftStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AllocationDraftStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == AllocationDraftStatus.ACTIVE || next == AllocationDraftStatus.CLOSED;
            }
            case ACTIVE -> {
                return next == AllocationDraftStatus.SUSPENDED;
            }
            case SUSPENDED -> {
                return next == AllocationDraftStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(AllocationDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation draft %s cannot move from %s to %s", code, status, next));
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

    public double effectiveLoad() {
        return Math.round(((double) sequence - (double) tenorDays) * 100.0) / 100.0;
    }

    public AllocationDraft copy() {
        return new AllocationDraft(code, label, region, tags, fxRate, sequence, segment, tenorDays, amount, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}

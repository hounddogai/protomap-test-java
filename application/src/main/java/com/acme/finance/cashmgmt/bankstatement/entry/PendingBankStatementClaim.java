package com.acme.finance.cashmgmt.bankstatement.entry;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A pending bank statement claim as the bank statement team keeps it. */
public final class PendingBankStatementClaim {
    private String code;
    private String label;
    private int updatedAt;
    private final String reviewer;
    private final int graceDays;
    private final String channel;
    private final List<String> tags;
    private PendingBankStatementClaimStatus status;

    public PendingBankStatementClaim(
            String code,
            String label,
            int updatedAt,
            String reviewer,
            int graceDays,
            String channel,
            List<String> tags,
            PendingBankStatementClaimStatus status) {
        this.code = code;
        this.label = label;
        this.updatedAt = updatedAt;
        this.reviewer = reviewer;
        this.graceDays = graceDays;
        this.channel = channel;
        this.tags = tags;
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

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getReviewer() {
        return reviewer;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getChannel() {
        return channel;
    }

    public List<String> getTags() {
        return tags;
    }

    public PendingBankStatementClaimStatus getStatus() {
        return status;
    }

    public void setStatus(PendingBankStatementClaimStatus status) {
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

    public boolean canMoveTo(PendingBankStatementClaimStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == PendingBankStatementClaimStatus.DRAINING;
            }
            case READY -> {
                return next == PendingBankStatementClaimStatus.STOPPED;
            }
            case DRAINING -> {
                return next == PendingBankStatementClaimStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(PendingBankStatementClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending bank statement claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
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

    public double adjustedExposure() {
        return Math.round(((double) updatedAt - (double) graceDays) * 100.0) / 100.0;
    }

    public PendingBankStatementClaim copy() {
        return new PendingBankStatementClaim(code, label, updatedAt, reviewer, graceDays, channel, tags, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}

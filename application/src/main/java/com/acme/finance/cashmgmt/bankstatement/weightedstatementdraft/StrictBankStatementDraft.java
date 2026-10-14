package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A strict bank statement draft as the bank statement team keeps it. */
public final class StrictBankStatementDraft {
    private String code;
    private final String name;
    private double interestRate;
    private String category;
    private int expiresAt;
    private final double approvalLimit;
    private final List<String> tags;
    private double minimum;
    private final int updatedAt;
    private StrictBankStatementDraftStatus status;

    public StrictBankStatementDraft(
            String code,
            String name,
            double interestRate,
            String category,
            int expiresAt,
            double approvalLimit,
            List<String> tags,
            double minimum,
            int updatedAt,
            StrictBankStatementDraftStatus status) {
        this.code = code;
        this.name = name;
        this.interestRate = interestRate;
        this.category = category;
        this.expiresAt = expiresAt;
        this.approvalLimit = approvalLimit;
        this.tags = tags;
        this.minimum = minimum;
        this.updatedAt = updatedAt;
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

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public StrictBankStatementDraftStatus getStatus() {
        return status;
    }

    public void setStatus(StrictBankStatementDraftStatus status) {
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

    public boolean canMoveTo(StrictBankStatementDraftStatus next) {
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
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == StrictBankStatementDraftStatus.COMPLETED || next == StrictBankStatementDraftStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == StrictBankStatementDraftStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(StrictBankStatementDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict bank statement draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "strict bank statement draft", code);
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
        return Math.round(((double) expiresAt - minimum) * 100.0) / 100.0;
    }

    public StrictBankStatementDraft copy() {
        return new StrictBankStatementDraft(
                code,
                name,
                interestRate,
                category,
                expiresAt,
                approvalLimit,
                tags,
                minimum,
                updatedAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}

package com.acme.finance.spendctl.receipt.request;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A adaptive receipt request. Its code is unique within a tenant. */
public final class AdaptiveReceiptRequest {
    private String code;
    private final String name;
    private final int attempts;
    private final List<String> tags;
    private final double budget;
    private final double amount;
    private String checksum;
    private AdaptiveReceiptRequestStatus status;

    public AdaptiveReceiptRequest(
            String code,
            String name,
            int attempts,
            List<String> tags,
            double budget,
            double amount,
            String checksum,
            AdaptiveReceiptRequestStatus status) {
        this.code = code;
        this.name = name;
        this.attempts = attempts;
        this.tags = tags;
        this.budget = budget;
        this.amount = amount;
        this.checksum = checksum;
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

    public int getAttempts() {
        return attempts;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getBudget() {
        return budget;
    }

    public double getAmount() {
        return amount;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public AdaptiveReceiptRequestStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveReceiptRequestStatus status) {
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

    public boolean canMoveTo(AdaptiveReceiptRequestStatus next) {
        switch (status) {
            case CREATED -> {
                return next == AdaptiveReceiptRequestStatus.VALIDATED || next == AdaptiveReceiptRequestStatus.RETIRED;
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
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveReceiptRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive receipt request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double projectedLoad() {
        return Math.round(amount * (double) attempts * 100.0) / 100.0;
    }

    public AdaptiveReceiptRequest copy() {
        return new AdaptiveReceiptRequest(code, name, attempts, tags, budget, amount, checksum, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}

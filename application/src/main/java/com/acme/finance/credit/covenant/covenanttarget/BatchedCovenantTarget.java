package com.acme.finance.credit.covenant.covenanttarget;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A batched covenant target as the covenant team keeps it. */
public final class BatchedCovenantTarget {
    private String code;
    private String label;
    private final int quantity;
    private final double amount;
    private final List<String> tags;
    private final double discount;
    private BatchedCovenantTargetStatus status;

    public BatchedCovenantTarget(
            String code,
            String label,
            int quantity,
            double amount,
            List<String> tags,
            double discount,
            BatchedCovenantTargetStatus status) {
        this.code = code;
        this.label = label;
        this.quantity = quantity;
        this.amount = amount;
        this.tags = tags;
        this.discount = discount;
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

    public int getQuantity() {
        return quantity;
    }

    public double getAmount() {
        return amount;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getDiscount() {
        return discount;
    }

    public BatchedCovenantTargetStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedCovenantTargetStatus status) {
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

    public boolean canMoveTo(BatchedCovenantTargetStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == BatchedCovenantTargetStatus.WITHDRAWN;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(BatchedCovenantTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched covenant target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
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
        return Math.round(((double) quantity + discount) * 100.0) / 100.0;
    }

    public BatchedCovenantTarget copy() {
        return new BatchedCovenantTarget(code, label, quantity, amount, tags, discount, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}

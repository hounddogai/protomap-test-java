package com.acme.finance.regreport.filing.quota;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One filing plan, with what the planners need to act on it. */
public final class FilingPlan {
    private final String code;
    private final String label;
    private final int attempts;
    private final List<String> tags;
    private final boolean pinned;
    private final String name;
    private final double amount;
    private FilingPlanStatus status;

    public FilingPlan(
            String code,
            String label,
            int attempts,
            List<String> tags,
            boolean pinned,
            String name,
            double amount,
            FilingPlanStatus status) {
        this.code = code;
        this.label = label;
        this.attempts = attempts;
        this.tags = tags;
        this.pinned = pinned;
        this.name = name;
        this.amount = amount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getAttempts() {
        return attempts;
    }

    public List<String> getTags() {
        return tags;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getName() {
        return name;
    }

    public double getAmount() {
        return amount;
    }

    public FilingPlanStatus getStatus() {
        return status;
    }

    public void setStatus(FilingPlanStatus status) {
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

    public boolean canMoveTo(FilingPlanStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == FilingPlanStatus.PENDING || next == FilingPlanStatus.CLOSED;
            }
            case PENDING -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == FilingPlanStatus.SUSPENDED;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(FilingPlanStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing plan %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "filing plan", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double projectedValue() {
        return Math.round((amount - (double) attempts) * 100.0) / 100.0;
    }

    public FilingPlan copy() {
        return new FilingPlan(code, label, attempts, tags, pinned, name, amount, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}

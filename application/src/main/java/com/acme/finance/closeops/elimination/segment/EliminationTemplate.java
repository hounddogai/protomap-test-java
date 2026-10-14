package com.acme.finance.closeops.elimination.segment;

import com.acme.finance.kit.text.Text;

/** One elimination template, with what the planners need to act on it. */
public final class EliminationTemplate {
    private final String code;
    private final String name;
    private final boolean pinned;
    private final double budget;
    private final String source;
    private EliminationTemplateStatus status;

    public EliminationTemplate(
            String code,
            String name,
            boolean pinned,
            double budget,
            String source,
            EliminationTemplateStatus status) {
        this.code = code;
        this.name = name;
        this.pinned = pinned;
        this.budget = budget;
        this.source = source;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public boolean isPinned() {
        return pinned;
    }

    public double getBudget() {
        return budget;
    }

    public String getSource() {
        return source;
    }

    public EliminationTemplateStatus getStatus() {
        return status;
    }

    public void setStatus(EliminationTemplateStatus status) {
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

    public boolean canMoveTo(EliminationTemplateStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(EliminationTemplateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("elimination template %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double measuredValue() {
        return budget;
    }

    public EliminationTemplate copy() {
        return new EliminationTemplate(code, name, pinned, budget, source, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}

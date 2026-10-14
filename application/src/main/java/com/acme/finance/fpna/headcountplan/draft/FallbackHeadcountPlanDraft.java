package com.acme.finance.fpna.headcountplan.draft;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A fallback headcount plan draft as the headcount plan team keeps it. */
public final class FallbackHeadcountPlanDraft {
    private String code;
    private String title;
    private final boolean visible;
    private int attempts;
    private final double principal;
    private final List<String> tags;
    private final boolean pinned;
    private final double cost;
    private FallbackHeadcountPlanDraftStatus status;

    public FallbackHeadcountPlanDraft(
            String code,
            String title,
            boolean visible,
            int attempts,
            double principal,
            List<String> tags,
            boolean pinned,
            double cost,
            FallbackHeadcountPlanDraftStatus status) {
        this.code = code;
        this.title = title;
        this.visible = visible;
        this.attempts = attempts;
        this.principal = principal;
        this.tags = tags;
        this.pinned = pinned;
        this.cost = cost;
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

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isVisible() {
        return visible;
    }

    public int getAttempts() {
        return attempts;
    }

    public void setAttempts(int attempts) {
        this.attempts = attempts;
    }

    public double getPrincipal() {
        return principal;
    }

    public List<String> getTags() {
        return tags;
    }

    public boolean isPinned() {
        return pinned;
    }

    public double getCost() {
        return cost;
    }

    public FallbackHeadcountPlanDraftStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackHeadcountPlanDraftStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(FallbackHeadcountPlanDraftStatus next) {
        switch (status) {
            case NEW -> {
                return next == FallbackHeadcountPlanDraftStatus.QUEUED || next == FallbackHeadcountPlanDraftStatus.RUNNING;
            }
            case QUEUED -> {
                return next == FallbackHeadcountPlanDraftStatus.DONE;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(FallbackHeadcountPlanDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback headcount plan draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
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
        return Math.round((principal + (double) attempts) * 100.0) / 100.0;
    }

    public FallbackHeadcountPlanDraft copy() {
        return new FallbackHeadcountPlanDraft(code, title, visible, attempts, principal, tags, pinned, cost, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}

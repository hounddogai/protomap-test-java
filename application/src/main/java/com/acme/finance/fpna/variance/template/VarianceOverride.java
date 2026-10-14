package com.acme.finance.fpna.variance.template;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A variance override as the variance team keeps it. */
public final class VarianceOverride {
    private String code;
    private String title;
    private final double score;
    private String glAccount;
    private final List<String> tags;
    private String label;
    private final double principal;
    private VarianceOverrideStatus status;

    public VarianceOverride(
            String code,
            String title,
            double score,
            String glAccount,
            List<String> tags,
            String label,
            double principal,
            VarianceOverrideStatus status) {
        this.code = code;
        this.title = title;
        this.score = score;
        this.glAccount = glAccount;
        this.tags = tags;
        this.label = label;
        this.principal = principal;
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

    public double getScore() {
        return score;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getPrincipal() {
        return principal;
    }

    public VarianceOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(VarianceOverrideStatus status) {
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

    public boolean canMoveTo(VarianceOverrideStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING, ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == VarianceOverrideStatus.SUSPENDED;
            }
            case SUSPENDED -> {
                return next == VarianceOverrideStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(VarianceOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("variance override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, title);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double weightedVolume() {
        return Math.round(principal * score * 100.0) / 100.0;
    }

    public VarianceOverride copy() {
        return new VarianceOverride(code, title, score, glAccount, tags, label, principal, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}

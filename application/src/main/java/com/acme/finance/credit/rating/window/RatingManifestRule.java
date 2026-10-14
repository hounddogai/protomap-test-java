package com.acme.finance.credit.rating.window;

import java.util.List;

/** A rule a rating manifest must pass. Check returns its problems, or none. */
public interface RatingManifestRule {
    List<String> check(RatingManifest item);
}
